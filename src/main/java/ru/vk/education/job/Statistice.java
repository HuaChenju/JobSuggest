package ru.vk.education.job;

import ru.vk.education.job.job.Job;
import ru.vk.education.job.job.JobService;
import ru.vk.education.job.match.MatchService;
import ru.vk.education.job.user.User;
import ru.vk.education.job.user.UserService;

import java.util.*;
import java.util.stream.Collectors;

public class Statistice {
    private final UserService userService;
    private final JobService jobService;
    private final MatchService matchService;

    public Statistice(UserService userService, JobService jobService, MatchService matchService) {
        this.userService = userService;
        this.jobService = jobService;
        this.matchService = matchService;
    }

    public List<Job> statExp(int required) {
        return jobService.getListJobs().stream().filter(x -> x.requiredExperience() >= required)
               .toList();
    }

    public List<User> statMatch(int required) {
        return userService.list().stream().
        filter(x -> matchService.getMatchForUser(x.getName()).size() >= required).toList();
    }

    public List<String> statTopSkills(int required) {
        return userService.list().stream().flatMap(x -> x.getSkills().stream()).collect(Collectors.groupingBy(skill -> skill, Collectors.counting()))
                .entrySet().stream().sorted((a, b) -> Long.compare(b.getValue(), a.getValue())).limit(required)
                .map(Map.Entry::getKey).toList();
    }
}
