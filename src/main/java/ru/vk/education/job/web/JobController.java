package ru.vk.education.job.web;

import org.springframework.web.bind.annotation.*;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.repository.JobService;

import java.util.HashSet;
import java.util.List;

@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @GetMapping
    public List<Job> getJobs() {
        return jobService.getListJobs();
    }

    @PostMapping
    public Job createJob(
            @RequestParam String title,
            @RequestParam double exp,
            @RequestParam String tags,
            @RequestParam String company
    ) {
        HashSet<String> tagSet = new HashSet<>(List.of(tags.split(",")));
        return jobService.addJob(title, exp, tagSet, company);
    }
}
