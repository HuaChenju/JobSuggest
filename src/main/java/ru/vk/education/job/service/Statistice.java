package ru.vk.education.job.service;

import org.springframework.stereotype.Service;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.repository.JobService;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.repository.UserService;

import java.util.*;
import java.util.stream.Collectors;

@Service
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
        return jobService.getListJobs().stream().filter(x -> x.getExp() >= required)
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
