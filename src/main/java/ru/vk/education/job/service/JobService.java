package ru.vk.education.job.service;

import org.springframework.stereotype.Service;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.repository.JobRepository;

import java.util.*;

@Service
public class JobService {
    private final JobRepository jobRepository;

    public JobService(JobRepository jobRepository) {
        this.jobRepository = jobRepository;
    }

    public Job addJob(String title, double exp, HashSet<String> tags, String company) {
        return jobRepository.addJobToRepo(title, exp, tags, company);
    }

    public List<Job> getListJobs() {
        return jobRepository.getAllJobs();
    }
}
