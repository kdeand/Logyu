package org.dean.heapeck.services;

import jakarta.transaction.Transactional;
import org.dean.heapeck.dto.EntryRequest;
import org.dean.heapeck.dto.EntryResponse;
import org.dean.heapeck.entities.Entry;
import org.dean.heapeck.entities.Project;
import org.dean.heapeck.entities.User;
import org.dean.heapeck.exceptions.EntryNotFoundException;
import org.dean.heapeck.exceptions.ProjectNotFoundException;
import org.dean.heapeck.repositories.EntryRepository;
import org.dean.heapeck.repositories.ProjectRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;
import java.util.Objects;

@Service
public class EntryService {

    private final EntryRepository entryRepository;
    private final ProjectRepository projectRepository;

    public EntryService(EntryRepository entryRepository, ProjectRepository projectRepository) {
        this.entryRepository = entryRepository;
        this.projectRepository = projectRepository;
    }

    private User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        return (User) authentication.getPrincipal();
    }

    public EntryResponse toResponse(Entry entry) {
        return new EntryResponse(
                entry.getId(),
                entry.getProject().getId(),
                entry.getEntryNumber(),
                entry.getTitle(),
                entry.getDescription(),
                entry.getPhotoUrl(),
                entry.getCreated_at()
        );
    }

    //entrycounter

    //create
    @Transactional
    public EntryResponse createEntry(EntryRequest request){
        //getProject id
        Project project = projectRepository
                .findById(request.getProject())
                .orElseThrow(() ->
                        new ProjectNotFoundException(
                                "Project not found with ID: " + request.getProject()
                        )
                );
        if(!projectRepository.existsById(project.getId())) {
            throw new IllegalStateException("This project doesn't exist");
        }
        int nextNumber = project.getLastEntryNumber() + 1;
        project.setLastEntryNumber(nextNumber);

        Entry entry = new Entry();
        //call entryCount, pass entryid

        entry.setProject(project);
        //entry number need to figure out automatic numbering
        entry.setEntryNumber(nextNumber);
        entry.setTitle(request.getTitle());
        entry.setDescription(request.getDescription());
        entry.setPhotoUrl(request.getPhoto_url());

        Entry savedEntry = entryRepository.save(entry);
        return toResponse(savedEntry);
    }

    //get
    //get all entries for a project
    @PreAuthorize("hasRole('ADMIN')")
    public List<EntryResponse> getAllEntry() {
        return entryRepository.findAll().stream().map(this::toResponse).toList();
    }

    //getById

    public EntryResponse getEntryById(Long id) throws AccessDeniedException {
        User currentUser = getCurrentUser();

        Entry entry = entryRepository.findById(id).orElseThrow(() -> new EntryNotFoundException("No entry found with this id "+ id));

        if (!Objects.equals(
                currentUser.getId(),
                entry.getProject().getUser().getId()
        )) {
            throw new AccessDeniedException("You do not own this entry.");
        }
        return toResponse(entry);
    }

    //update
    public EntryResponse updateEntry(Long id, EntryRequest request)
            throws AccessDeniedException {

        User currentUser = getCurrentUser();

        Entry existingEntry = entryRepository.findById(id)
                .orElseThrow(() -> new EntryNotFoundException(
                        "Entry not found with this id: " + id
                ));

        if (!currentUser.getId().equals(
                existingEntry.getProject().getUser().getId())) {

            throw new AccessDeniedException(
                    "You do not own this entry."
            );
        }
        existingEntry.setTitle(request.getTitle());
        existingEntry.setDescription(request.getDescription());
        existingEntry.setPhotoUrl(request.getPhoto_url());

        Entry updatedEntry = entryRepository.save(existingEntry);

        System.out.println(request.getDescription());
        return toResponse(updatedEntry);
    }
    //delete
    public void deleteEntry(Long id) throws AccessDeniedException {
        User currentUser = getCurrentUser();

        Entry entry = entryRepository.findById(id)
                .orElseThrow(() -> new EntryNotFoundException(
                        "Entry not found with id: " + id
                ));

        if (!currentUser.getId().equals(entry.getProject().getUser().getId())) {
            throw new AccessDeniedException("You do not own this entry.");
        }

        entryRepository.delete(entry);
    }

}
