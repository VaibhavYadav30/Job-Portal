package com.assign.jobportal.controller;

import com.assign.jobportal.model.Job;
import com.assign.jobportal.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController         // handles HTTP requests, returns JSON
@RequestMapping("/api/jobs")
@CrossOrigin("*")       // allows frontend (HTML) to call this API
public class JobController {

    @Autowired
    private JobService jobService;


    @GetMapping
    public List<Job> getAllJobs() {
        return jobService.getAllJobs();
    }


    @PostMapping
    public Job addJob(@RequestBody Job job) {
        return jobService.addJob(job);
    }


    @DeleteMapping("/{id}")
    public void deleteJob(@PathVariable Long id) {
        jobService.deleteJob(id);
    }


    @GetMapping("/search")
    public List<Job> search(@RequestParam String keyword) {
        return jobService.searchJobs(keyword);
    }
}