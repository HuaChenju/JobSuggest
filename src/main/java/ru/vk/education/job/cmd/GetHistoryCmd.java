package ru.vk.education.job.cmd;

import ru.vk.education.job.FileService;
import ru.vk.education.job.UserInput;

public class GetHistoryCmd implements Command<Void> {
    private final FileService fileService;

    public GetHistoryCmd(FileService fileService) {
        this.fileService = fileService;
    }

    @Override
    public String name() {
        return "history";
    }

    @Override
    public Void execute(String[] args) {
        fileService.getHistory().forEach(System.out::println);
        return null;
    }


}
