package ru.vk.education.job.cmd;

import ru.vk.education.job.domain.Job;
import ru.vk.education.job.repository.JobService;

import java.util.Arrays;
import java.util.HashSet;

public class AddJobCmd implements Command<Job>{

    private final JobService jobService;
    public AddJobCmd(JobService jobService){
        this.jobService = jobService;
    }

    @Override
    public String name() {
        return "job";
    }

    @Override
    public Job execute(String[] args) {
        return jobService.addJob(args[0], parseExp(args), parseTags(args), parseCompany(args));
    }

    private double parseExp(String[] str) {
        for (String s : str) {
            if (s.startsWith("--exp")) {
                return Double.parseDouble(s.substring(6));

            }
        }
        return 0;
    }

    private HashSet<String> parseTags(String[] str) {
        HashSet<String> tags = new HashSet<>();
        for (String s : str) {
            if (s.startsWith("--tags")) {
                tags.addAll(Arrays.asList(s.substring(7).split(",")));
                return tags;
            }
        }
        return tags;
    }

    private String parseCompany(String[] str) {
        for (String s : str) {
            if (s.startsWith("--company")) {
                return s.substring(10);
            }
        }
        return "";
    }
}
