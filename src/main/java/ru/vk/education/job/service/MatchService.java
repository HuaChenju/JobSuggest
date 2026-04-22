package ru.vk.education.job.service;

import org.springframework.stereotype.Service;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.repository.JobService;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.repository.UserService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;


@Service
public class MatchService {
    ConcurrentHashMap<String, List<Job>> mapJobs = new ConcurrentHashMap<>();
    JobService jobService;
    UserService userService;
    SkillBasedMatching skillBasedMatching;

    public MatchService(JobService jobService, SkillBasedMatching skillBasedMatching, UserService userService) {
        this.jobService = jobService;
        this.skillBasedMatching = skillBasedMatching;
        this.userService = userService;
    }

    public List<Job> getMatchForUser(String name) {
        User user = userService.getUser(name);
        List<Job> jobList = new ArrayList<>();

        for (Job job : jobService.getListJobs()) {
            if (skillBasedMatching.match(user, job) > 0) {
                jobList.add(job);
            }
        }

        jobList.sort(
                Comparator.comparingDouble((Job j) -> skillBasedMatching.match(user, j))
                        .reversed()
        );

        return jobList;
    }

    public ConcurrentHashMap<String, List<Job>> getMapJobs() {
        return mapJobs;
    }


}
