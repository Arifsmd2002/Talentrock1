package com.talentrox.service;

import com.talentrox.entity.Milestone;
import com.talentrox.entity.Project;
import com.talentrox.repository.MilestoneRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MilestoneService {

    @Autowired
    private MilestoneRepository milestoneRepository;

    public Milestone save(Milestone milestone) {
        return milestoneRepository.save(milestone);
    }

    public List<Milestone> findByProject(Project project) {
        return milestoneRepository.findByProject(project);
    }

    public Milestone findById(Long id) {
        return milestoneRepository.findById(id).orElse(null);
    }

    public void updateStatus(Long id, Milestone.MilestoneStatus status) {
        Milestone milestone = findById(id);
        if (milestone != null) {
            milestone.setStatus(status);
            milestoneRepository.save(milestone);
        }
    }
}
