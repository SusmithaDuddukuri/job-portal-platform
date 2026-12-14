package com.jobportal.controller;

import com.jobportal.entity.User;
import com.jobportal.service.ApplicationService;
import com.jobportal.service.FileStorageService;
import com.jobportal.service.JobService;
import com.jobportal.service.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class ApplicationController {

    private final ApplicationService applicationService;
    private final JobService jobService;
    private final UserService userService;
    private final FileStorageService fileStorageService;

    public ApplicationController(ApplicationService applicationService, JobService jobService,
                                 UserService userService, FileStorageService fileStorageService) {
        this.applicationService = applicationService;
        this.jobService = jobService;
        this.userService = userService;
        this.fileStorageService = fileStorageService;
    }

    @GetMapping("/apply/{jobId}")
    public String applyForm(@PathVariable Long jobId, Model model,
                            @AuthenticationPrincipal UserDetails userDetails) {
        User user = userService.findByUsername(userDetails.getUsername());
        if (applicationService.hasApplied(jobId, user.getId())) {
            return "redirect:/jobs/" + jobId;
        }
        model.addAttribute("job", jobService.getJobById(jobId));
        return "application/apply";
    }

    @PostMapping("/apply/{jobId}")
    public String apply(@PathVariable Long jobId,
                        @RequestParam(required = false) String coverLetter,
                        @RequestParam(required = false) MultipartFile resume,
                        @AuthenticationPrincipal UserDetails userDetails,
                        RedirectAttributes redirectAttributes) {
        try {
            // Validate cover letter
            if (coverLetter == null || coverLetter.trim().length() < 20) {
                redirectAttributes.addFlashAttribute("error", "Cover letter is required (minimum 20 characters).");
                return "redirect:/apply/" + jobId;
            }

            User user = userService.findByUsername(userDetails.getUsername());
            String resumeUrl = null;
            if (resume != null && !resume.isEmpty()) {
                resumeUrl = fileStorageService.storeFile(resume);
            }

            applicationService.applyForJob(jobId, user.getId(), coverLetter.trim(), resumeUrl);
            redirectAttributes.addFlashAttribute("success", "Application submitted successfully!");
            return "redirect:/seeker/applications";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/jobs/" + jobId;
        }
    }
}