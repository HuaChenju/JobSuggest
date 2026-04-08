package ru.vk.education.job.user;

import java.util.*;

public class UserService {
    private final Map<String, User> userByName = new HashMap<>();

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
