package ru.vk.education.job.domain;

import java.util.HashSet;

public class Job {
    private final String title;
    private final String company;
    private HashSet<String> tags;
    private final double exp;


    public Job(String title, double exp, HashSet<String> tags, String company) {
        this.title = title;
        this.exp = exp;
        this.tags = tags;
        this.company = company;
    }

    public String getTitle() {
        return title;
    }



    public String printJob() {
        return  title + " at " + company;
    }

    public boolean requiresSkill(final String skill) {
        return tags.contains(skill);
    }

    public double getExp() {
        return exp;
    }

    public String getCompany() {
        return company;
    }

    public HashSet<String> getTags() {
        return tags;
    }

}
