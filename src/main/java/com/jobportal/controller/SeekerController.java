package com.jobportal.controller;

import com.jobportal.entity.*;
import com.jobportal.service.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/seeker")
public class SeekerController {

    private final UserService userService;
    private final JobSeekerService jobSeekerService;
    private final ApplicationService applicationService;
    private final SavedJobService savedJobService;
    private final JobAlertService jobAlertService;
    private final FileStorageService fileStorageService;

    public SeekerController(UserService userService, JobSeekerService jobSeekerService,
                            ApplicationService applicationService, SavedJobService savedJobService,
                            JobAlertService jobAlertService, FileStorageService fileStorageService) {
        this.userService = userService;
        this.jobSeekerService = jobSeekerService;
        this.applicationService = applicationService;
        this.savedJobService = savedJobService;
        this.jobAlertService = jobAlertService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        JobSeekerProfile profile = jobSeekerService.getByUserId(user.getId());
        List<Application> applications = applicationService.getApplicationsByUser(user.getId());
        List<SavedJob> savedJobs = savedJobService.getSavedJobs(user.getId());
        model.addAttribute("user", user);
        model.addAttribute("profile", profile);
        model.addAttribute("applications", applications);
        model.addAttribute("savedJobs", savedJobs);
        model.addAttribute("applicationCount", applications.size());
        model.addAttribute("savedCount", savedJobs.size());
        return "seeker/dashboard";
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        model.addAttribute("profile", jobSeekerService.getByUserId(user.getId()));
        return "seeker/profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@ModelAttribute JobSeekerProfile profile,
                                @RequestParam(required = false) MultipartFile resumeFile,
                                @AuthenticationPrincipal UserDetails userDetails,
                                RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(userDetails.getUsername());
            if (resumeFile != null && !resumeFile.isEmpty()) {
                String url = fileStorageService.storeFile(resumeFile);
                profile.setResumeUrl(url);
            }
            jobSeekerService.updateProfile(user.getId(), profile);
            redirectAttributes.addFlashAttribute("success", "Profile updated!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/seeker/profile";
    }

    @GetMapping("/applications")
    public String applications(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        model.addAttribute("applications", applicationService.getApplicationsByUser(user.getId()));
        return "seeker/applications";
    }

    @GetMapping("/saved")
    public String savedJobs(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        model.addAttribute("savedJobs", savedJobService.getSavedJobs(user.getId()));
        return "seeker/saved";
    }

    @GetMapping("/alerts")
    public String alerts(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        model.addAttribute("alerts", jobAlertService.getAlertsByUser(user.getId()));
        model.addAttribute("newAlert", new JobAlert());
        return "seeker/alerts";
    }

    @PostMapping("/alerts")
    public String createAlert(@ModelAttribute JobAlert alert,
                              @AuthenticationPrincipal UserDetails userDetails,
                              RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(userDetails.getUsername());
            jobAlertService.createAlert(user.getId(), alert);
            redirectAttributes.addFlashAttribute("success", "Job alert created!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/seeker/alerts";
    }

    @PostMapping("/alerts/{id}/delete")
    public String deleteAlert(@PathVariable Long id,
                              @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByUsername(userDetails.getUsername());
        jobAlertService.deleteAlert(id, user.getId());
        return "redirect:/seeker/alerts";
    }

    @PostMapping("/alerts/{id}/toggle")
    public String toggleAlert(@PathVariable Long id,
                              @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByUsername(userDetails.getUsername());
        jobAlertService.toggleAlert(id, user.getId());
        return "redirect:/seeker/alerts";
    }
}
