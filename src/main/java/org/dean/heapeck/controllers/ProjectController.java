package org.dean.heapeck.controllers;

import jakarta.validation.Valid;
import org.dean.heapeck.dto.ProjectRequest;
import org.dean.heapeck.dto.ProjectResponse;
import org.dean.heapeck.services.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.nio.file.AccessDeniedException;
import java.util.List;

@RestController
@RequestMapping("/api/projects")
public class ProjectController {

    private final ProjectService projectService;

    public ProjectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    @GetMapping
    public ResponseEntity<List<ProjectResponse>> Projects(@RequestBody Long user) {

        List<ProjectResponse> projects = projectService.getAllProjects(user);
        return ResponseEntity.ok(projects);
    }

    @GetMapping("/api/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id) throws AccessDeniedException {
        ProjectResponse project = projectService.getProjectById(id);

        if(project == null) {
            ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(project);
    }

    @PostMapping
    public ResponseEntity<ProjectResponse> createProject(@RequestBody @Valid ProjectRequest project){
        ProjectResponse createdProject = projectService.createProject(project);

        return ResponseEntity.status(201).body(createdProject);

    }

    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(@PathVariable Long id, ProjectRequest project) throws AccessDeniedException {
        ProjectResponse updatedProject = projectService.updateProject(id, project);

        if (updatedProject == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(updatedProject);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProject(@PathVariable Long id, ProjectRequest request) throws AccessDeniedException {
        boolean deleted = projectService.deleteProject(id, request);

        if(!deleted) {
            ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
