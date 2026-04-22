package ru.vk.education.job.cmd;

import ru.vk.education.job.service.Statistice;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.domain.User;

public class StatCmd implements Command<Void> {
    Statistice statistice;

    public StatCmd(Statistice statistice) {
        this.statistice = statistice;
    }

    @Override
    public Void execute(String[] args) {
        switch (args[0]) {
            case "--exp": executeExp(Integer.parseInt(args[1])); break;
            case "--match": executeMatch(Integer.parseInt(args[1])); break;
            case "--top-skills": executeTopSkills(Integer.parseInt(args[1])); break;
        }

        return null;
    }

    @Override
    public String name() {
        return "stat";
    }

    private void executeExp(int required) {

        statistice.statExp(required).stream().map(Job::printJob).sorted().forEach(System.out::println);
    }

    private void executeMatch(int required) {
        statistice.statMatch(required).stream().map(User::printUser).sorted().forEach(System.out::println);
    }

    private void executeTopSkills(int required) {
        statistice.statTopSkills(required).forEach(System.out::println);
    }

}
