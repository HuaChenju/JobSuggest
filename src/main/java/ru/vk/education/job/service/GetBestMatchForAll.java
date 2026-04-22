package ru.vk.education.job.service;

import ru.vk.education.job.domain.Job;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.repository.UserService;

import java.util.List;

public class GetBestMatchForAll implements Runnable {
    // в них ConcurrentHashMap
    MatchService matchService;
    UserService userService;
    public GetBestMatchForAll(MatchService matchService,  UserService userService) {
        this.matchService = matchService;
        this.userService = userService;
    }

    @Override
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
