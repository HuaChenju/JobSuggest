package ru.vk.education.job.handler;

import ru.vk.education.job.cli.UserInput;
import ru.vk.education.job.cmd.Command;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class CommandHandler implements Handler {
    private final Map<String, Command<?>> commands;

    public CommandHandler(List<Command<?>> commands) {
        this.commands = commands.stream().collect(Collectors.toMap(Command::name, command -> command));
    }

    @Override
    public void handle(UserInput userInput) {
        commands.get(userInput.command()).execute(userInput.args());
    }
}
