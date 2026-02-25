package com.talentrox.service;

import com.talentrox.entity.Project;
import com.talentrox.entity.User;
import com.talentrox.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProjectService {

    @Autowired
    private ProjectRepository projectRepository;

    public Project save(Project project) {
        return projectRepository.save(project);
    }

    public List<Project> findAll() {
        return projectRepository.findAll();
    }

    public Project findById(Long id) {
        return projectRepository.findById(id).orElse(null);
    }

    public List<Project> findByClient(User client) {
        return projectRepository.findByClient(client);
    }

    public List<Project> findByFreelancer(User freelancer) {
        return projectRepository.findByFreelancer(freelancer);
    }

    public List<Project> findOpenProjects() {
        return projectRepository.findByStatus(Project.ProjectStatus.PENDING);
    }

    public long countAll() {
        return projectRepository.count();
    }
}
