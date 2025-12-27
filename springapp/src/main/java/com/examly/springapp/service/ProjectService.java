package com.examly.springapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Project;
import com.examly.springapp.repository.ProjectRepo;

@Service
public class ProjectService {
    
    @Autowired
    private ProjectRepo projectRepo;
    
    public Project saveProject(Project project) {
        return projectRepo.save(project);
    }
    
    public List<Project> getAllProjects() {
        return projectRepo.findAll();
    }
    
    public Optional<Project> getProjectById(Long id) {
        return projectRepo.findById(id);
    }
    
    public Project updateProject(Long id, Project project) {
        project.setProjectId(id);
        return projectRepo.save(project);
    }
    
    public List<Project> getProjectsByStatus(String status) {
        return projectRepo.findByStatus(status);
    }
}
