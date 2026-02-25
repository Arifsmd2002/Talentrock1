package com.talentrox.repository;

import com.talentrox.entity.Milestone;
import com.talentrox.entity.Project;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MilestoneRepository extends JpaRepository<Milestone, Long> {
    List<Milestone> findByProject(Project project);
}
