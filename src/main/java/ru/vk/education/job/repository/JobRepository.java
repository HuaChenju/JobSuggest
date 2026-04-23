package ru.vk.education.job.repository;

import ru.vk.education.job.domain.Job;

import java.util.*;

public class JobRepository {
    private final HashMap<String, Job> jobs = new LinkedHashMap<>();

    public Job addJobToRepo(String title, double exp, HashSet<String> tags, String company) {
        if (jobs.containsKey(title)) {
            return jobs.get(title);
        }
        Job job = new Job(title, exp, tags, company);
        jobs.put(job.getTitle(), job);
        return job;
    }

    public Job getJobByTitle(String title) {
        return jobs.get(title);
    }

    public List<Job> getAllJobs() {
        return new ArrayList<>(jobs.values());
    }
}
