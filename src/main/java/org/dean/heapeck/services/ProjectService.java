package org.dean.heapeck.services;

import org.dean.heapeck.dto.ProjectRequest;
import org.dean.heapeck.dto.ProjectResponse;
import org.dean.heapeck.entities.Project;
import org.dean.heapeck.entities.User;
import org.dean.heapeck.exceptions.ProjectNotFoundException;
import org.dean.heapeck.repositories.ProjectRepository;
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
                project.getUser(),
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
        //make the project
        //any checks? no, the id is automatically created
        //getSomething right
        //does it need to sit with a new user? Yes it does.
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

        //pretty sure this needs a lot more logic? like checking if the id exists
        //todo: clean this, put more checks and figure out the logic

        User currentUser = getCurrentUser();

        Project currentProject = projectRepository.findById(request.getUser().getId()).orElseThrow(()
                -> new ProjectNotFoundException("Project not found with name: " + request.getName()));

        if (!currentUser.getId().equals(currentProject.getUser().getId())) {
            throw new AccessDeniedException(
                    "You do not own this project"
            );
        }

        currentProject.setUser(currentUser);
        currentProject.setName(request.getName());
        currentProject.setDescription(request.getDescription());
        currentProject.setUpdated_at(LocalDateTime.now());

        Project savedProject = projectRepository.save(currentProject);

        return toResponse(savedProject);
    }
    //deleteproject
    //switch this to the appropriate business logic
    public boolean deleteProject(Long id) {
        if(!projectRepository.existsById(id)) {
            return false;
        }
        projectRepository.deleteById(id);
        return true;
    }
}
