package com.talentrox.controller;

import com.talentrox.entity.Message;
import com.talentrox.entity.Project;
import com.talentrox.entity.User;
import com.talentrox.service.MessageService;
import com.talentrox.service.ProjectService;
import com.talentrox.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageApiController {

    @Autowired
    private MessageService messageService;

    @Autowired
    private ProjectService projectService;

    @Autowired
    private UserService userService;

    @GetMapping("/project/{projectId}")
    public List<Message> getMessages(@PathVariable Long projectId) {
        Project project = projectService.findById(projectId);
        return messageService.findByProject(project);
    }

    @PostMapping("/send")
    public Message sendMessage(@RequestParam Long projectId,
            @RequestParam String content,
            @AuthenticationPrincipal UserDetails userDetails) {
        User sender = userService.findByEmail(userDetails.getUsername()).orElse(null);
        Project project = projectService.findById(projectId);
        User receiver = project.getClient().getId().equals(sender.getId()) ? project.getFreelancer()
                : project.getClient();

        Message message = Message.builder()
                .project(project)
                .sender(sender)
                .receiver(receiver)
                .content(content)
                .timestamp(LocalDateTime.now())
                .isRead(false)
                .build();

        return messageService.save(message);
    }

    @GetMapping("/unread")
    public int getUnreadCount(@AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByEmail(userDetails.getUsername()).orElse(null);
        return messageService.findUnreadMessages(user).size();
    }
}
