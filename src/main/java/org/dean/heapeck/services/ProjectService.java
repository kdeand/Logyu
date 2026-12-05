package org.dean.heapeck.services;

import org.dean.heapeck.dto.ProjectResponse;
import org.dean.heapeck.entities.Project;
import org.dean.heapeck.entities.User;
import org.dean.heapeck.exceptions.ProjectNotFoundException;
import org.dean.heapeck.repositories.ProjectRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.util.List;

@Service
public class ProjectService {
    private final ProjectRepository projectRepository;

    public ProjectService(ProjectRepository projectRepository) {
        this.projectRepository = projectRepository;
    }

    public ProjectResponse toResponse(Project project) {
        return new ProjectResponse(
                project.getUser(),
                project.getName(),
                project.getCreated_at()
        );
    }

    private User getCurrentUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return (User) authentication.getPrincipal();
    }

    //get all

    public List<ProjectResponse> getAllProjects(Long user) {
        return projectRepository.findAllByUser_Id(user).stream().map(this::toResponse).toList();
    }

    //get all by id
    public ProjectResponse getProjectById(Long id) throws AccessDeniedException {
        //getcurrentuser
        User currentUser = getCurrentUser();
        //if statement

        Project project = projectRepository.findById(id).orElseThrow(() -> new ProjectNotFoundException("User not found with ID: " + id));

        if (!currentUser.getId().equals(project.getUser().getId())) {
            throw new AccessDeniedException(
                    "You do not own this project"
            );
        }

        return toResponse(project);
    }
    //createproject

    //updateproject

    //deleteproject
}
