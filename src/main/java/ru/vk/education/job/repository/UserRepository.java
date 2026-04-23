package ru.vk.education.job.repository;

import ru.vk.education.job.domain.User;

import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class UserRepository {
    private final ConcurrentHashMap<String, User> userByName = new ConcurrentHashMap<>();

    public User createUserInRepo(String username, HashSet<String> skills, double experience) {
        User User = new User(username, skills, experience);
        if (userByName.containsKey(username)) {
            return userByName.get(username);
        }
        userByName.put(username, User);
        return User;
    }

    public List<User> getAllUsers() {
        return userByName.values().stream().toList();
    }

    public User getUserByName(String username) {
        return userByName.get(username);
    }
}
