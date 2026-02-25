package com.talentrox.controller;

import com.talentrox.entity.Bid;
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
import java.math.BigDecimal;

@Controller
@RequestMapping("/freelancer")
public class FreelancerController {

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
        User freelancer = userService.findByEmail(userDetails.getUsername()).orElse(null);
        if (freelancer == null)
            return "redirect:/login";

        model.addAttribute("freelancer", freelancer);
        model.addAttribute("bids", bidService.findByFreelancer(freelancer));
        model.addAttribute("projects", projectService.findByFreelancer(freelancer));
        model.addAttribute("wallet", walletService.findByUser(freelancer));

        return "freelancer/dashboard";
    }

    @GetMapping("/browse-projects")
    public String browseProjects(Model model) {
        model.addAttribute("projects", projectService.findOpenProjects());
        return "freelancer/browse-projects";
    }

    @PostMapping("/project/{projectId}/bid")
    public String placeBid(@PathVariable("projectId") Long projectId, @ModelAttribute Bid bid,
            @AuthenticationPrincipal UserDetails userDetails) {
        User freelancer = userService.findByEmail(userDetails.getUsername()).orElse(null);
        Project project = projectService.findById(projectId);

        bid.setId(null); // Ensure we're creating a new bid
        bid.setFreelancer(freelancer);
        bid.setProject(project);
        bidService.save(bid);

        return "redirect:/freelancer/dashboard";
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
