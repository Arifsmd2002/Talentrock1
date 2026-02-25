package com.talentrox.service;

import com.talentrox.entity.Message;
import com.talentrox.entity.Project;
import com.talentrox.entity.User;
import com.talentrox.repository.MessageRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class MessageService {

    @Autowired
    private MessageRepository messageRepository;

    public Message save(Message message) {
        return messageRepository.save(message);
    }

    public List<Message> findByProject(Project project) {
        return messageRepository.findByProjectOrderByTimestampAsc(project);
    }

    public List<Message> findUnreadMessages(User receiver) {
        return messageRepository.findByReceiverAndIsReadFalse(receiver);
    }
}
