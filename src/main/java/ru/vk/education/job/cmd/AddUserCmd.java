package ru.vk.education.job.cmd;

import ru.vk.education.job.service.MatchService;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.repository.UserService;

import java.util.Arrays;
import java.util.HashSet;

public class AddUserCmd implements Command<User> {
    private  final UserService userService;
    private final MatchService matchService;
    public AddUserCmd(UserService userService, MatchService matchService) {
        this.userService = userService;
        this.matchService = matchService;
    }


    @Override
    public String name() {
        return "user";
    }

    @Override
    public User execute(String[] str) {
        String name = parseName(str);
        double exp = parseExp(str);
        HashSet<String> skills = parseSkill(str);
        User user = userService.createUser(name, skills, exp);
        matchService.getMatchForUser(name);

        return user;
    }

    private String parseName(String[] str) {
        return str[0];
    }

    private double  parseExp(String[] str) {
        double exp;
        for (String s : str) {
            if (s.startsWith("--exp")) {
                exp = Double.parseDouble(s.substring(6));
                return exp;
            }
        }
        return 0;
    }

    private  HashSet<String> parseSkill(String[] str) {
        HashSet<String> skills = new HashSet<>();
        for (String s : str) {
            if (s.startsWith("--skill")) {
                skills.addAll(Arrays.asList(s.substring(9).split(",")));
                return skills;
            }
        }
        return skills;
    }
}
