package org.dean.heapeck.services;

import org.dean.heapeck.dto.ProjectRequest;
import org.dean.heapeck.dto.ProjectResponse;
import org.dean.heapeck.dto.UserRequest;
import org.dean.heapeck.entities.Project;
import org.dean.heapeck.entities.User;
import org.dean.heapeck.exceptions.EntryNotFoundException;
import org.dean.heapeck.exceptions.ProjectNotFoundException;
import org.dean.heapeck.repositories.ProjectRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;


import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.getName(),
                project.getDescription(),
                project.getCreated_at(),
                project.getUpdated_at()
        );
    }

    private User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();
        return (User) authentication.getPrincipal();
    }

    //get all
    //where do I even get this
    @PreAuthorize("hasRole('ADMIN')")
    public List<ProjectResponse> getAllProjects(Long user) {
        return projectRepository.findAllByUser_Id(user).stream().map(this::toResponse).toList();
    }

    //get all by id
    public ProjectResponse getProjectById(Long id) throws AccessDeniedException {
        //getcurrentuser
        User currentUser = getCurrentUser();

        Project project = projectRepository.findById(id).orElseThrow(() -> new ProjectNotFoundException("User not found with ID: " + id));

        if (!currentUser.getId().equals(project.getUser().getId())) {
            throw new AccessDeniedException(
                    "You do not own this project"
            );
        }

        return toResponse(project);
    }
    //createproject
    public ProjectResponse createProject(ProjectRequest request){
        User currentUser = getCurrentUser();
        Project project = new Project();

        project.setUser(currentUser);
        project.setName(request.getName());
        project.setDescription(request.getDescription());

        Project savedProject = projectRepository.save(project);

        return toResponse(savedProject);
    }

    //updateproject
    public ProjectResponse updateProject(Long id, ProjectRequest request) throws AccessDeniedException{
        User currentUser = getCurrentUser();

        Project existingProject = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException(
                        "Project not FOund with this id: " + id
                ));

        if (!currentUser.getId().equals(existingProject.getUser().getId())) {
            throw new AccessDeniedException(
                    "You do not own this project"
            );
        }

        existingProject.setUser(currentUser);
        existingProject.setName(request.getName());
        existingProject.setDescription(request.getDescription());
        existingProject.setUpdated_at(LocalDateTime.now());

        Project savedProject = projectRepository.save(existingProject);

        return toResponse(savedProject);
    }
    //deleteproject
    public void deleteProject(Long id) throws AccessDeniedException {
        User currentUser = getCurrentUser();
        Project project = projectRepository.findById(id)
                .orElseThrow(() -> new ProjectNotFoundException(
                        "Project not found with this id: " + id
                ));

        if (!currentUser.getId().equals(project.getUser().getId())) {
            throw new AccessDeniedException(
                    "You do not own this project"
            );
        }

        projectRepository.deleteById(id);

    }
}
