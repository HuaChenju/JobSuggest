package ru.vk.education.job.web;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ru.vk.education.job.service.Statistice;
import ru.vk.education.job.domain.Job;
import ru.vk.education.job.domain.User;

import java.util.List;

@RestController
@RequestMapping("/stat")
public class StatController {
    private final Statistice statistice;

    @Autowired
    public StatController(Statistice statistice) {
        this.statistice = statistice;
    }

    @GetMapping("/exp")
    public List<Job> statExp(@RequestParam int exp)
    {
        return statistice.statExp(exp);
    }

    @GetMapping("/match")
    public List<User> statMatch(@RequestParam int required) {
        return statistice.statMatch(required);
    }


    @GetMapping("/skills")
    public List<String> statSkills(@RequestParam int required) {
        return statistice.statTopSkills(required);
    }
}
