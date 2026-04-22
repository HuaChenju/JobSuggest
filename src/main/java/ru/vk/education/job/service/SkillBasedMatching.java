package ru.vk.education.job.service;

import org.springframework.stereotype.Component;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.domain.User;


@Component
public class SkillBasedMatching {

    public double match(User user, Job job) {
        long overlap = user.countSkillOverlapWith(job);
        return user.hasEnoughExperience(job) ? overlap : overlap / 2.0;
    }


}
