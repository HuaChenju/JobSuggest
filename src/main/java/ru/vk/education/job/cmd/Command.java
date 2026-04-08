package ru.vk.education.job.cmd;

public interface Command<R> {
    String name();

    R execute(String[] args);
}
