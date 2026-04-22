package ru.vk.education.job.cmd;


import ru.vk.education.job.repository.UserService;

public class UserListCmd implements Command<Void> {
    private final UserService userService;

    public UserListCmd(UserService userService) {
        this.userService = userService;
    }

    @Override
    public String name() {
        return "user-list";
    }

    @Override
    public Void execute(String[] args) {
        userService.list().forEach(user -> System.out.println(user.printUser()));
        return null;
    }
}
