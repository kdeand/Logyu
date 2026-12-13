package org.dean.heapeck.services;

import jakarta.transaction.Transactional;
import org.dean.heapeck.dto.EntryRequest;
import org.dean.heapeck.dto.EntryResponse;
import org.dean.heapeck.entities.Entry;
import org.dean.heapeck.entities.Project;
import org.dean.heapeck.exceptions.EntryNotFoundException;
import org.dean.heapeck.exceptions.ProjectNotFoundException;
import org.dean.heapeck.repositories.EntryRepository;
import org.dean.heapeck.repositories.ProjectRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EntryService {

    private final EntryRepository entryRepository;
    private final ProjectRepository projectRepository;

    public EntryService(EntryRepository entryRepository, ProjectRepository projectRepository) {
        this.entryRepository = entryRepository;
        this.projectRepository = projectRepository;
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
        //rbac for access ?? < -- figure this out honestly
        Project project = projectRepository.findById(request.getProject().getId()).orElseThrow(() -> new ProjectNotFoundException("Project not found with ID: " + request.getProject()));

        if(!projectRepository.existsById(project.getId())) {
            throw new IllegalStateException("This project doesn't exist");
        }
        int nextNumber = project.getLastEntryNumber() + 1;
        project.setLastEntryNumber(nextNumber);

        Entry entry = new Entry();
        //call entryCount, pass entryid

        entry.setProject(request.getProject());
        //entry number need to figure out automatic numbering
        entry.setEntryNumber(nextNumber);
        entry.setTitle(request.getTitle());
        entry.setDescription(request.getDescription());
        entry.setPhotoUrl(request.getPhoto_url());

        Entry savedEntry = entryRepository.save(entry);
        return toResponse(savedEntry);
    }

    //get

    public List<EntryResponse> getAllEntry() {
        return entryRepository.findAll().stream().map(this::toResponse).toList();
    }

    //getById
    public EntryResponse getEntryById(Long id){
        Entry entry = entryRepository.findById(id).orElseThrow(() -> new EntryNotFoundException("No entry found with this id "+ id));
        return toResponse(entry);
    }

    //update
    public EntryResponse updateEntry(Long id, EntryRequest request) {
        //still confused on how it is with logic that has cascading parents. might check it out, might not lmaoooo
        Entry existingEntry = entryRepository.findById(id).orElseThrow(() -> new EntryNotFoundException("Entry not found with this id: " + id));

        existingEntry.setTitle(request.getTitle());
        existingEntry.setDescription(request.getDescription());
        existingEntry.setPhotoUrl(request.getPhoto_url());

        Entry updatedEntry = entryRepository.save(existingEntry);

        return toResponse(updatedEntry);
    }
    //delete
    public boolean deleteEntry(Long id) {
        if(!entryRepository.existsById(id)) {
            return false;
        }

        entryRepository.deleteById(id);
        return true;
    }

}
