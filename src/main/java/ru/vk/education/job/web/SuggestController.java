package ru.vk.education.job.web;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.service.MatchService;

import java.util.List;

@RestController
@RequestMapping("/suggest")
public class SuggestController {
    private final MatchService matchService;

    @Autowired
    public SuggestController(MatchService matchService) {
        this.matchService = matchService;
    }

    @GetMapping
    public List<Job> suggest(@RequestParam String userName) {
        List<Job> jobs = matchService.getMatchForUser(userName);

        if (jobs.size() > 2) {
            return jobs.subList(0, 2);
        }

        return jobs;
    }
}
