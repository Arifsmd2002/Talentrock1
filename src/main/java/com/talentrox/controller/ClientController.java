package com.talentrox.controller;

import com.talentrox.entity.Project;
import com.talentrox.entity.User;
import com.talentrox.service.BidService;
import com.talentrox.service.ProjectService;
import com.talentrox.service.UserService;
import com.talentrox.service.WalletService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.stream.Collectors;
import java.math.BigDecimal;

@Controller
@RequestMapping("/client")
public class ClientController {

    @Autowired
    private ProjectService projectService;

    @Autowired
    private UserService userService;

    @Autowired
    private BidService bidService;

    @Autowired
    private WalletService walletService;

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User client = userService.findByEmail(userDetails.getUsername()).orElse(null);
        if (client == null)
            return "redirect:/login";

        model.addAttribute("client", client);
        model.addAttribute("projects", projectService.findByClient(client));
        model.addAttribute("wallet", walletService.findByUser(client));

        // Stats
        long totalProjects = projectService.findByClient(client).size();
        model.addAttribute("totalProjects", totalProjects);

        return "client/dashboard";
    }

    @GetMapping("/post-project")
    public String postProjectForm(Model model) {
        model.addAttribute("project", new Project());
        return "client/post-project";
    }

    @PostMapping("/post-project")
    public String postProject(@ModelAttribute Project project, @AuthenticationPrincipal UserDetails userDetails) {
        User client = userService.findByEmail(userDetails.getUsername()).orElse(null);
        project.setClient(client);
        projectService.save(project);
        return "redirect:/client/dashboard";
    }

    @GetMapping("/project/{id}/bids")
    public String viewBids(@PathVariable Long id, Model model) {
        Project project = projectService.findById(id);
        model.addAttribute("project", project);
        model.addAttribute("bids", bidService.findByProject(project));
        return "client/view-bids";
    }

    @PostMapping("/bid/{id}/accept")
    public String acceptBid(@PathVariable Long id) {
        bidService.acceptBid(id);
        return "redirect:/client/dashboard";
    }

    @PostMapping("/project/{id}/release-payment")
    public String releasePayment(@PathVariable Long id, @AuthenticationPrincipal UserDetails userDetails) {
        Project project = projectService.findById(id);
        User client = userService.findByEmail(userDetails.getUsername()).orElse(null);
        if (project.getClient().getId().equals(client.getId()) && project.getStatus() == Project.ProjectStatus.ACTIVE) {
            walletService.transferPayment(client, project.getFreelancer(), project.getBudget());
            project.setStatus(Project.ProjectStatus.COMPLETED);
            projectService.save(project);
        }
        return "redirect:/client/dashboard";
    }

    @GetMapping("/matching/{projectId}")
    public String matching(@PathVariable Long projectId, Model model) {
        Project project = projectService.findById(projectId);
        List<User> freelancers = userService.findAll().stream()
                .filter(u -> u.getRole() == User.Role.ROLE_FREELANCER)
                .collect(Collectors.toList());

        // Simple matching logic: skill overlap
        model.addAttribute("project", project);
        model.addAttribute("freelancers", freelancers);
        return "client/matching";
    }

    @GetMapping("/chat/{projectId}")
    public String chat(@PathVariable Long projectId, Model model) {
        Project project = projectService.findById(projectId);
        model.addAttribute("project", project);
        return "chat";
    }

    @GetMapping("/wallet")
    public String wallet(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByEmail(userDetails.getUsername()).orElse(null);
        model.addAttribute("wallet", walletService.findByUser(user));
        model.addAttribute("transactions", walletService.getTransactionHistory(user));
        return "wallet";
    }

    @PostMapping("/wallet/add")
    public String addBalance(@RequestParam BigDecimal amount, @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByEmail(userDetails.getUsername()).orElse(null);
        walletService.addBalance(user, amount);
        return "redirect:/" + user.getRole().toString().replace("ROLE_", "").toLowerCase() + "/wallet";
    }
}
