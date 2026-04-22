package ru.vk.education.job.cmd;

import ru.vk.education.job.service.MatchService;
import ru.vk.education.job.domain.Job;

import java.util.List;

public class SuggestCmd implements Command<Void> {
    MatchService matchService;
    public SuggestCmd(MatchService matchService) {
        this.matchService = matchService;
    }

    @Override
    public String name() {
        return "suggest";
    }

    @Override
    public Void execute(String[] args) {
        List<Job> list = matchService.getMatchForUser(args[0]);
        if (list.size() > 2) list = list.subList(0, 2);
        list.forEach(x -> System.out.println(x.printJob()));
        return null;
    }
}
