package com.talentrox.repository;

import com.talentrox.entity.Bid;
import com.talentrox.entity.Project;
import com.talentrox.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BidRepository extends JpaRepository<Bid, Long> {
    List<Bid> findByProject(Project project);

    List<Bid> findByFreelancer(User freelancer);
}
