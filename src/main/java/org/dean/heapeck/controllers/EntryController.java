package org.dean.heapeck.controllers;

import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.dean.heapeck.dto.EntryRequest;
import org.dean.heapeck.dto.EntryResponse;
import org.dean.heapeck.dto.ProfileResponse;
import org.dean.heapeck.services.EntryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.sql.ClientInfoStatus;
import java.util.List;

@RestController
@RequestMapping("/api/entries")
public class EntryController {

    private final EntryService entryService;

    public EntryController(EntryService entryService) {
        this.entryService = entryService;
    }

    @GetMapping
    public ResponseEntity<List<EntryResponse>> Entries() {
        List<EntryResponse> entry = entryService.getAllEntry();
        return ResponseEntity.ok(entry);
    }

    @GetMapping("/api/{id}")
    public ResponseEntity<EntryResponse> getEntryById(@PathVariable Long id){
        EntryResponse entry = entryService.getEntryById(id);

        if(entry == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(entry);
    }

    @PostMapping
    public ResponseEntity<EntryResponse> createEntry (@RequestBody @Valid EntryRequest request) {
        EntryResponse createdEntry = entryService.createEntry(request);

        return ResponseEntity.status(201).body(createdEntry);
    }

    @PutMapping
    public ResponseEntity<EntryResponse> updateEntry(@PathVariable Long id, EntryRequest request) throws AccessDeniedException {
        EntryResponse updatedEntry = entryService.updateEntry(id, request);

        if(updatedEntry == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedEntry);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEntry(@PathVariable Long id, EntryRequest request) throws AccessDeniedException {
        boolean deleted = entryService.deleteEntry(id, request);

        if(!deleted) {
            ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
