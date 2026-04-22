package ru.vk.education.job.cli;

import ru.vk.education.job.cmd.*;
import ru.vk.education.job.handler.CommandHandler;
import ru.vk.education.job.handler.LoggedCommandHandler;
import ru.vk.education.job.repository.JobService;
import ru.vk.education.job.service.GetBestMatchForAll;
import ru.vk.education.job.service.MatchService;
import ru.vk.education.job.service.SkillBasedMatching;
import ru.vk.education.job.repository.UserService;
import ru.vk.education.job.service.Statistice;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.List;
import java.util.Scanner;



public class Main {
    private static final UserService USER_REPOSITORY = new UserService();
    private static final JobService JOB_REPOSITORY = new JobService();
    private static final SkillBasedMatching skillBasedMatching = new SkillBasedMatching();
    private static final MatchService matchService = new MatchService(JOB_REPOSITORY, skillBasedMatching, USER_REPOSITORY);
    private static final FileService fileService = new FileService("history.txt");
    private static final Statistice statistice = new Statistice(USER_REPOSITORY, JOB_REPOSITORY, matchService);



    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        CommandHandler commandHandler = new CommandHandler(List.of(
                new AddUserCmd(USER_REPOSITORY, matchService),
                new UserListCmd(USER_REPOSITORY),
                new AddJobCmd(JOB_REPOSITORY),
                new JobListCmd(JOB_REPOSITORY),
                new SuggestCmd(matchService),
                new GetHistoryCmd(fileService),
                new StatCmd(statistice)
        ));

        LoggedCommandHandler loggedCommandHandler = new LoggedCommandHandler(commandHandler, fileService);

        ScheduledExecutorService executor = Executors.newScheduledThreadPool(1);

        GetBestMatchForAll task = new GetBestMatchForAll(matchService, USER_REPOSITORY);

        executor.scheduleAtFixedRate(task, 0, 15, TimeUnit.SECONDS);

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

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            executor.shutdown();

            try {
                if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException e) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
            }
        }));    }
}