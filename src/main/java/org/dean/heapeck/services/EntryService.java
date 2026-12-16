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
    @PreAuthorize("hasRole('ADMIN')")
    public EntryResponse getEntryById(Long id){
        Entry entry = entryRepository.findById(id).orElseThrow(() -> new EntryNotFoundException("No entry found with this id "+ id));
        return toResponse(entry);
    }

    //update
    public EntryResponse updateEntry(Long id, EntryRequest request) throws AccessDeniedException {
        User currentUser = getCurrentUser();
        Project project = projectRepository
                .findById(request.getProject())
                .orElseThrow(() ->
                        new ProjectNotFoundException(
                                "Project not found with ID: " + request.getProject()
                        )
                );
        if(!currentUser.getId().equals(project.getUser().getId())){
            throw new AccessDeniedException(
                    "This project does not belong to you"
            );
        }

        Entry existingEntry = entryRepository.findById(id).orElseThrow(() -> new EntryNotFoundException("Entry not found with this id: " + id));

        existingEntry.setTitle(request.getTitle());
        existingEntry.setDescription(request.getDescription());
        existingEntry.setPhotoUrl(request.getPhoto_url());

        Entry updatedEntry = entryRepository.save(existingEntry);

        return toResponse(updatedEntry);
    }
    //delete
    public boolean deleteEntry(Long id, EntryRequest request) throws AccessDeniedException {
        User currentUser = getCurrentUser();
        Project project = projectRepository
                .findById(request.getProject())
                .orElseThrow(() ->
                        new ProjectNotFoundException(
                                "Project not found!"
                        )
                );
        if(!currentUser.getId().equals(project.getUser().getId())){
            throw new AccessDeniedException(
                    "This entry does not belong to you."
            );
        }
        if(!entryRepository.existsById(id)) {
            return false;
        }

        entryRepository.deleteById(id);
        return true;
    }

}
