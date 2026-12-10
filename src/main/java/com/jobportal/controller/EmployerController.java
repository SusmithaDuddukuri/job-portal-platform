package com.jobportal.controller;

import com.jobportal.entity.*;
import com.jobportal.service.*;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/employer")
public class EmployerController {

    private final UserService userService;
    private final EmployerService employerService;
    private final JobService jobService;
    private final ApplicationService applicationService;
    private final JobSeekerService jobSeekerService;

    public EmployerController(UserService userService, EmployerService employerService,
                              JobService jobService, ApplicationService applicationService,
                              JobSeekerService jobSeekerService) {
        this.userService = userService;
        this.employerService = employerService;
        this.jobService = jobService;
        this.applicationService = applicationService;
        this.jobSeekerService = jobSeekerService;
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        EmployerProfile profile = employerService.getByUserId(user.getId());
        List<Job> jobs = jobService.getJobsByEmployer(profile.getId());

        long activeCount = 0;
        for (Job j : jobs) {
            if ("ACTIVE".equals(j.getStatus())) {
                activeCount++;
            }
        }

        model.addAttribute("user", user);
        model.addAttribute("profile", profile);
        model.addAttribute("jobs", jobs);
        model.addAttribute("totalJobs", jobs.size());
        model.addAttribute("activeJobs", activeCount);
        return "employer/dashboard";
    }

    @GetMapping("/jobs/new")
    public String newJobForm(Model model) {
        model.addAttribute("job", new Job());
        return "employer/job-form";
    }

    @PostMapping("/jobs")
    public String createJob(@ModelAttribute Job job,
                            @AuthenticationPrincipal UserDetails userDetails,
                            RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(userDetails.getUsername());
            jobService.createJob(job, user.getId());
            redirectAttributes.addFlashAttribute("success", "Job posted successfully!");
            return "redirect:/employer/dashboard";
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
            return "redirect:/employer/jobs/new";
        }
    }

    @GetMapping("/jobs/{id}/edit")
    public String editJobForm(@PathVariable Long id, Model model,
                              @AuthenticationPrincipal UserDetails userDetails) {
        Job job = jobService.getJobById(id);
        User user = userService.findByUsername(userDetails.getUsername());
        if (!job.getEmployer().getUser().getId().equals(user.getId())) {
            return "redirect:/employer/dashboard";
        }
        model.addAttribute("job", job);
        return "employer/job-form";
    }

    @PostMapping("/jobs/{id}")
    public String updateJob(@PathVariable Long id, @ModelAttribute Job job,
                            @AuthenticationPrincipal UserDetails userDetails,
                            RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(userDetails.getUsername());
            jobService.updateJob(id, job, user.getId());
            redirectAttributes.addFlashAttribute("success", "Job updated successfully!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/employer/dashboard";
    }

    @PostMapping("/jobs/{id}/close")
    public String closeJob(@PathVariable Long id,
                           @AuthenticationPrincipal UserDetails userDetails,
                           RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(userDetails.getUsername());
            jobService.closeJob(id, user.getId());
            redirectAttributes.addFlashAttribute("success", "Job closed.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/employer/dashboard";
    }

    @PostMapping("/jobs/{id}/delete")
    public String deleteJob(@PathVariable Long id,
                            @AuthenticationPrincipal UserDetails userDetails,
                            RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(userDetails.getUsername());
            jobService.deleteJob(id, user.getId());
            redirectAttributes.addFlashAttribute("success", "Job deleted.");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/employer/dashboard";
    }

    @GetMapping("/jobs/{id}/applications")
    public String viewApplications(@PathVariable Long id, Model model,
                                   @AuthenticationPrincipal UserDetails userDetails) {
        Job job = jobService.getJobById(id);
        User user = userService.findByUsername(userDetails.getUsername());
        if (!job.getEmployer().getUser().getId().equals(user.getId())) {
            return "redirect:/employer/dashboard";
        }
        List<Application> applications = applicationService.getApplicationsByJob(id);
        model.addAttribute("job", job);
        model.addAttribute("applications", applications);
        return "employer/applications";
    }

    @PostMapping("/applications/{id}/status")
    public String updateApplicationStatus(@PathVariable Long id,
                                          @RequestParam String status,
                                          @RequestParam Long jobId,
                                          @AuthenticationPrincipal UserDetails userDetails,
                                          RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(userDetails.getUsername());
            applicationService.updateStatus(id, status, user.getId());
            redirectAttributes.addFlashAttribute("success", "Status updated to " + status);
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/employer/jobs/" + jobId + "/applications";
    }

    @GetMapping("/profile")
    public String profile(@AuthenticationPrincipal UserDetails userDetails, Model model) {
        User user = userService.findByUsername(userDetails.getUsername());
        model.addAttribute("profile", employerService.getByUserId(user.getId()));
        return "employer/profile";
    }

    @PostMapping("/profile")
    public String updateProfile(@ModelAttribute EmployerProfile profile,
                                @AuthenticationPrincipal UserDetails userDetails,
                                RedirectAttributes redirectAttributes) {
        try {
            User user = userService.findByUsername(userDetails.getUsername());
            employerService.updateProfile(user.getId(), profile);
            redirectAttributes.addFlashAttribute("success", "Profile updated!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/employer/profile";
    }

    @GetMapping("/candidates")
    public String searchCandidates(@RequestParam(required = false) String keyword,
                                   @RequestParam(required = false) String location,
                                   Model model) {
        List<JobSeekerProfile> candidates = jobSeekerService.searchCandidates(keyword, location);
        model.addAttribute("candidates", candidates);
        model.addAttribute("keyword", keyword);
        model.addAttribute("location", location);
        return "employer/candidates";
    }
}
