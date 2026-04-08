package ru.vk.education.job.match;

import ru.vk.education.job.job.Job;
import ru.vk.education.job.user.User;

public class SkillBasedMatching {

    public double match(User user, Job job) {
        long overlap = user.countSkillOverlapWith(job);
        return user.hasEnoughExperience(job) ? overlap : overlap / 2.0;
    }


}
