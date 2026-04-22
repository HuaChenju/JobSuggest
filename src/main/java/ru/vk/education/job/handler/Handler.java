package ru.vk.education.job.handler;

import ru.vk.education.job.cli.UserInput;

public interface Handler {
    void handle(UserInput userInput);
}
