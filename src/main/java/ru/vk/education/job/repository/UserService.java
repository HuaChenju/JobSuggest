package ru.vk.education.job.repository;

import org.springframework.stereotype.Service;
import ru.vk.education.job.domain.User;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
@Service
public class UserService {
    private final ConcurrentHashMap<String, User> userByName = new ConcurrentHashMap<>();

    public User createUser(String username, HashSet<String> skills, double experience) {
        User User = new User(username, skills, experience);
        if (userByName.containsKey(username)) {
            return userByName.get(username);
        }
        userByName.put(username, User);
        return User;
    }

    public List<User> list() {
        return userByName.values().stream().toList();
    }

    public User getUser(String username) {
        return userByName.get(username);
    }

}
