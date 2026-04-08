package ru.vk.education.job;

import ru.vk.education.job.cmd.*;
import ru.vk.education.job.handler.CommandHandler;
import ru.vk.education.job.handler.LoggedCommandHandler;
import ru.vk.education.job.job.JobService;
import ru.vk.education.job.match.MatchService;
import ru.vk.education.job.match.SkillBasedMatching;
import ru.vk.education.job.user.UserService;

import java.util.List;
import java.util.Scanner;



public class DemoApplication {
    private static final UserService userService = new UserService();
    private static final JobService jobService = new JobService();
    private static final SkillBasedMatching skillBasedMatching = new SkillBasedMatching();
    private static final MatchService matchService = new MatchService(jobService, skillBasedMatching, userService);
    private static final FileService fileService = new FileService("history.txt");
    private static final Statistice statistice = new Statistice(userService, jobService, matchService);

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        CommandHandler commandHandler = new CommandHandler(List.of(
                new AddUserCmd(userService),
                new UserListCmd(userService),
                new AddJobCmd(jobService),
                new JobListCmd(jobService),
                new SuggestCmd(matchService),
                new GetHistoryCmd(fileService),
                new StatCmd(statistice)
        ));

        LoggedCommandHandler loggedCommandHandler = new LoggedCommandHandler(commandHandler, fileService);

        for (String userInputHistory : fileService.getHistory()) {
            UserInput userInput = new UserInput(userInputHistory);
            if (userInput.command().equals("user") || userInput.command().equals("job")) {
                commandHandler.handle(userInput);
            }
        }

        while (true) {
            UserInput userInput = new UserInput(scanner.nextLine().trim());
            if (userInput.command().equalsIgnoreCase("exit")) break;
            if (userInput.command().isEmpty()) continue;

            loggedCommandHandler.handle(userInput);
        }
    }
}