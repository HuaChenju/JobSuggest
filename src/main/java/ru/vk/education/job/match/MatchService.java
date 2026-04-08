package ru.vk.education.job.match;

import ru.vk.education.job.job.Job;
import ru.vk.education.job.job.JobService;
import ru.vk.education.job.user.User;
import ru.vk.education.job.user.UserService;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;

public class MatchService {
    HashMap<String, List<Job>> mapJobs = new HashMap<>();
    JobService jobService;
    UserService userService;
    SkillBasedMatching skillBasedMatching;

    public MatchService(JobService jobService,  SkillBasedMatching skillBasedMatching, UserService userService) {
        this.jobService = jobService;
        this.skillBasedMatching = skillBasedMatching;
        this.userService = userService;
    }

    public List<Job> getMatchForUser(String name) {
        if (mapJobs.containsKey(name)) {
            return mapJobs.get(name);
        }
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

        mapJobs.put(name, jobList);
        return jobList;
    }



}
