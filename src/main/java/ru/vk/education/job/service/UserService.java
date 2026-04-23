package ru.vk.education.job.service;

import org.springframework.stereotype.Service;
import ru.vk.education.job.domain.User;
import ru.vk.education.job.repository.UserRepository;

import java.util.*;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String username, HashSet<String> skills, double experience) {

        return userRepository.createUserInRepo(username, skills, experience);
    }

    public List<User> list() {
        return userRepository.getAllUsers();
    }

    public User getUser(String username) {
        return userRepository.getUserByName(username);
    }

}
