package com.talentrox.repository;

import com.talentrox.entity.Message;
import com.talentrox.entity.Project;
import com.talentrox.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByProjectOrderByTimestampAsc(Project project);

    List<Message> findByReceiverAndIsReadFalse(User receiver);
}
