package com.talentrox.controller;

import com.talentrox.entity.User;
import com.talentrox.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class AuthController {

    @Autowired
    private UserService userService;

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/register/client")
    public String registerClientForm(Model model) {
        model.addAttribute("user", new User());
        return "register-client";
    }

    @PostMapping("/register/client")
    public String registerClient(@ModelAttribute User user) {
        user.setRole(User.Role.ROLE_CLIENT);
        userService.save(user);
        return "redirect:/login?registered";
    }

    @GetMapping("/register/freelancer")
    public String registerFreelancerForm(Model model) {
        model.addAttribute("user", new User());
        return "register-freelancer";
    }

    @PostMapping("/register/freelancer")
    public String registerFreelancer(@ModelAttribute User user) {
        user.setRole(User.Role.ROLE_FREELANCER);
        userService.save(user);
        return "redirect:/login?registered";
    }
}
