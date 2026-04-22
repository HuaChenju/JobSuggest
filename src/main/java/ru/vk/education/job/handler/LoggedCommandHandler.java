package ru.vk.education.job.handler;

import ru.vk.education.job.cli.FileService;
import ru.vk.education.job.cli.UserInput;

public class LoggedCommandHandler implements Handler {
    private final Handler delegate;
    private final FileService fileService;

    public LoggedCommandHandler(Handler delegate, FileService fileService) {
        this.fileService = fileService;
        this.delegate = delegate;
    }

    @Override
    public void handle(UserInput userInput) {
        delegate.handle(userInput);
        fileService.saveData(userInput);
    }
}
