package com.jobportal.controller;

import com.jobportal.entity.Job;
import com.jobportal.service.JobService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class HomeController {

    private final JobService jobService;

    public HomeController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping("/")
    public String home(Model model,
                       @RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String location,
                       @RequestParam(required = false) String jobType,
                       @RequestParam(required = false) String experienceLevel) {
        List<Job> jobs;
        if (keyword != null || location != null || jobType != null || experienceLevel != null) {
            jobs = jobService.searchJobs(keyword, location, jobType, experienceLevel);
        } else {
            jobs = jobService.getAllActiveJobs();
        }
        model.addAttribute("jobs", jobs);
        model.addAttribute("keyword", keyword);
        model.addAttribute("location", location);
        model.addAttribute("jobType", jobType);
        model.addAttribute("experienceLevel", experienceLevel);
        return "index";
    }

    @GetMapping("/jobs")
    public String jobs(Model model,
                       @RequestParam(required = false) String keyword,
                       @RequestParam(required = false) String location,
                       @RequestParam(required = false) String jobType,
                       @RequestParam(required = false) String experienceLevel) {
        return home(model, keyword, location, jobType, experienceLevel);
    }
}
