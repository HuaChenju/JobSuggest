package ru.vk.education.job.repository;

import org.springframework.stereotype.Service;
import ru.vk.education.job.domain.Job;

import java.util.*;

@Service
public class JobService {
    private final HashMap<String, Job> jobs = new LinkedHashMap<>();

    public Job addJob(String title, double exp, HashSet<String> tags, String company) {
        if (jobs.containsKey(title)) {
            return jobs.get(title);
        }
        Job job = new Job(title, exp, tags, company);
        jobs.put(job.getTitle(), job);
        return job;
    }

    public List<Job> getListJobs() {
        return new ArrayList<>(jobs.values());
    }
}
