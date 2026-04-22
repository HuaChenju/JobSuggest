package ru.vk.education.job.web;

import org.springframework.web.bind.annotation.*;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.repository.UserService;

import java.util.HashSet;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // получить всех пользователей
    @GetMapping
    public List<User> getAllUsers() {
        return userService.list();
    }

    // создать пользователя
    @PostMapping
    public User createUser(
            @RequestParam String name,
            @RequestParam String skills,
            @RequestParam double exp
    ) {
        HashSet<String> skillSet = new HashSet<>(List.of(skills.split(",")));
        return userService.createUser(name, skillSet, exp);
    }
}