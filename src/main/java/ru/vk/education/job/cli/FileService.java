package ru.vk.education.job.cli;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.List;

public class FileService {
    String fileName;

    FileService(String fileName) {
        this.fileName = fileName;
    }


    public void saveData(UserInput userInput) {
        try {
            Files.write(
                    Path.of(fileName),
                    List.of(userInput.log()),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND
            );
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<String> getHistory() {
        Path path = Path.of(fileName);

        try {
            // если файла нет — возвращаем пустой список
            if (!Files.exists(path)) {
                return List.of();
            }

            List<String> lines = Files.readAllLines(path);

            // если файл пустой
            if (lines.isEmpty()) {
                return List.of();
            }

            return lines;

        } catch (IOException e) {
            // не падаем, а просто игнорим и работаем дальше
            return List.of();
        }
    }
}
