package ru.vk.education.job.cmd;

import ru.vk.education.job.repository.JobService;


public class JobListCmd implements Command<Void> {
    private final JobService jobService;
    public JobListCmd(JobService jobService) {
        this.jobService = jobService;
    }

    @Override
    public String name() {
        return "job-list";
    }
    @Override
    public Void execute(String[] args) {
        jobService.getListJobs().forEach(job -> System.out.println(job.printJob()));
        return null;
    }
}
