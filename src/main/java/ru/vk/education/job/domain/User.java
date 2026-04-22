package ru.vk.education.job.domain;

import java.util.*;

public class User {
    private final String name;
    private HashSet<String> skills;
    private final double exp;

    public User(String name, HashSet<String> skills, double exp) {
        this.name = name;
        this.skills = skills;
        this.exp = exp;
    }

    public String printUser() {
        return  name + " " +String.join(",", skills) + " " + (int) exp;
    }

    public String getName() {
        return name;
    }

    public Double getExp() {
        return exp;
    }


     public List<String> getSkills() {
        return skills.stream().toList();
     }


    public long countSkillOverlapWith(final Job job) {
        return skills.stream()
                .filter(job::requiresSkill)
                .count();
    }

    public boolean hasEnoughExperience(final Job job) {
        return exp >= job.getExp();
    }
}
