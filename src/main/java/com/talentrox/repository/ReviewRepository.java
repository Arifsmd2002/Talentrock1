package com.talentrox.repository;

import com.talentrox.entity.Review;
import com.talentrox.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByReviewee(User reviewee);
}
