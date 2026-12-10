package com.jobportal.controller;

import com.jobportal.entity.Job;
import com.jobportal.entity.User;
import com.jobportal.service.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;
    private final UserService userService;
    private final ApplicationService applicationService;
    private final SavedJobService savedJobService;

    public JobController(JobService jobService, UserService userService,
                         ApplicationService applicationService, SavedJobService savedJobService) {
        this.jobService = jobService;
        this.userService = userService;
        this.applicationService = applicationService;
        this.savedJobService = savedJobService;
    }

    @GetMapping("/{id}")
    public String jobDetail(@PathVariable Long id, Model model,
                            @AuthenticationPrincipal UserDetails userDetails) {
        Job job = jobService.getJobByIdAndIncrementViews(id);
        model.addAttribute("job", job);

        if (userDetails != null) {
            User user = userService.findByUsername(userDetails.getUsername());
            model.addAttribute("hasApplied", applicationService.hasApplied(id, user.getId()));
            model.addAttribute("isSaved", savedJobService.isSaved(user.getId(), id));
            model.addAttribute("currentUser", user);
        }
        return "job/detail";
    }

    @PostMapping("/{id}/save")
    public String saveJob(@PathVariable Long id,
                          @AuthenticationPrincipal UserDetails userDetails,
                          RedirectAttributes redirectAttributes) {
        User user = userService.findByUsername(userDetails.getUsername());
        savedJobService.saveJob(user.getId(), id);
        redirectAttributes.addFlashAttribute("success", "Job saved successfully!");
        return "redirect:/jobs/" + id;
    }

    @PostMapping("/{id}/unsave")
    public String unsaveJob(@PathVariable Long id,
                            @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByUsername(userDetails.getUsername());
        savedJobService.unsaveJob(user.getId(), id);
        return "redirect:/jobs/" + id;
    }
}
