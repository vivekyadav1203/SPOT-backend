
package com.spot.backend.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.spot.backend.entity.Project;
import com.spot.backend.repository.ProjectRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProjectService {

    private final ProjectRepository projectRepository;

    // Create Project
    public Project createProject(Project project) {

        return projectRepository.save(project);
    }

    // Get All Projects
    public List<Project> getAllProjects() {

        return projectRepository.findAll();
    }

    // Get Project By ID
    public Project getProjectById(Long id) {

        return projectRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Project not found with ID: " + id)
                );
    }

    // Update Project
    public Project updateProject(Long id, Project projectDetails) {

        Project existingProject = getProjectById(id);

        existingProject.setProjectName(projectDetails.getProjectName());
        existingProject.setDescription(projectDetails.getDescription());
        existingProject.setStatus(projectDetails.getStatus());
        existingProject.setStartDate(projectDetails.getStartDate());
        existingProject.setEndDate(projectDetails.getEndDate());

        return projectRepository.save(existingProject);
    }

    // Delete Project
    public void deleteProject(Long id) {

        Project project = getProjectById(id);

        projectRepository.delete(project);
    }
}
