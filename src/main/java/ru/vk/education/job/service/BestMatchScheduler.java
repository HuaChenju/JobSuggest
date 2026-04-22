package ru.vk.education.job.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.repository.UserService;

import java.util.List;

@Component
public class BestMatchScheduler {

    private final MatchService matchService;
    private final UserService userService;

    public BestMatchScheduler(MatchService matchService, UserService userService) {
        this.matchService = matchService;
        this.userService = userService;
    }

    @Scheduled(fixedRate = 15000)
    public void run() {
        List<User> list = userService.list();

        for (User user : list) {
            List<Job> jobs = matchService.getMatchForUser(user.getName());

            if (jobs.isEmpty()) {
                continue;
            }

            Job job = jobs.get(0);
            System.out.println(user.getName() + ", лучшее предложение — " + job.printJob());
        }
    }
}