package ru.vk.education.job.cli;

import java.util.Arrays;

public class UserInput {
    private final String[] commandParts;

    public UserInput(String command) {
        this.commandParts = command.split("\\s+");
    }

    public String command() {
        return commandParts[0];
    }

    public String[] args() {
        return Arrays.copyOfRange(commandParts, 1, commandParts.length);
    }

    public String log() {
        return String.join(" ", commandParts);
    }


}
