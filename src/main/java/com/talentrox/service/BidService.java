package com.talentrox.service;

import com.talentrox.entity.Bid;
import com.talentrox.entity.Project;
import com.talentrox.entity.User;
import com.talentrox.repository.BidRepository;
import com.talentrox.repository.ProjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class BidService {

    @Autowired
    private BidRepository bidRepository;

    @Autowired
    private ProjectRepository projectRepository;

    public Bid save(Bid bid) {
        return bidRepository.save(bid);
    }

    public List<Bid> findByProject(Project project) {
        return bidRepository.findByProject(project);
    }

    public List<Bid> findByFreelancer(User freelancer) {
        return bidRepository.findByFreelancer(freelancer);
    }

    public Bid findById(Long id) {
        return bidRepository.findById(id).orElse(null);
    }

    @Transactional
    public void acceptBid(Long bidId) {
        Bid bid = findById(bidId);
        if (bid != null) {
            bid.setStatus(Bid.BidStatus.ACCEPTED);
            bidRepository.save(bid);

            Project project = bid.getProject();
            project.setFreelancer(bid.getFreelancer());
            project.setStatus(Project.ProjectStatus.ACTIVE);
            projectRepository.save(project);

            // Reject other bids
            List<Bid> otherBids = bidRepository.findByProject(project);
            for (Bid other : otherBids) {
                if (!other.getId().equals(bidId)) {
                    other.setStatus(Bid.BidStatus.REJECTED);
                    bidRepository.save(other);
                }
            }
        }
    }
}
