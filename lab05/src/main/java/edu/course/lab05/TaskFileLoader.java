package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileLoader {


    public LoadResult load(Path path) {
//        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<Task> tasks = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        try {
            List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);

            if (lines.isEmpty()) {
                throw new DataLoadingException("Файл пустой", null);
            }

            validateHeader(lines.getFirst());

            for (int i = 1; i < lines.size(); i++) {

                if (lines.get(i).isBlank()) {
                    continue;
                }

                try {
                    tasks.add( parseTask( lines.get(i) ) );
                } catch (TaskValidationException e) {

                    errors.add(new ValidationError(i + 1, e.getField(), e.getMessage()));
                }
            }

        } catch (IOException e) {
            throw new DataLoadingException("Ошибка чтения файла", e);
        }
        return new LoadResult(tasks, errors);
    }

    private void validateHeader(String headerLine) {
        String[] header = headerLine.split(";", -1);

        String[] expectedHeader = {
                "id",
                "title",
                "category",
                "estimatedHours",
                "status"
        };


        if (header.length != 5) {
            throw new DataLoadingException(
                    "Заголовок неправильный",
                    new IllegalArgumentException("Ожидалось 5 полей"));
        }

        for (int i = 0; i < expectedHeader.length; i++) {
            if (!expectedHeader[i].equals(header[i])) {

                throw new DataLoadingException(
                        "Заголовок неправильный",
                        new IllegalArgumentException(
                                "не " + header[i] + " а " + expectedHeader[i] +
                                        "структура загаловка: id;title;category;estimatedHours;status"
                        )
                );
            }
        }
    }

    private Task parseTask(String line) {
        String[] arr = line.split(";", -1);

        if (arr.length != 5) {
            throw new TaskValidationException(
                    "record",
                    "Неверное количество полей"
            );
        }

//        int hours = Integer.parseInt(arr[3]);
        int hours;

        try {
            hours = Integer.parseInt(arr[3]);
        } catch (NumberFormatException e) {
            throw new TaskValidationException(
                    "estimatedHours",
                    "Некорректное количество часов"
            );
        }

        if (arr[0].isBlank()) {
            throw new TaskValidationException(
                    "id",
                    "Id задачи не должен быть пустым"
            );
        }
        if (arr[1].isBlank()) {
            throw new TaskValidationException(
                    "title",
                    "Название задачи не должно быть пустым"
            );
        }
        if (arr[2].isBlank()) {
            throw new TaskValidationException(
                    "category",
                    "Категоря не должен быть пустым"
            );
        }
        if (hours <= 0) {
            throw new TaskValidationException(
                    "estimatedHours",
                    "Количество часов должно быть больше нуля"
            );
        }
//        if (!arr[4].equals("READY")
//                && !arr[4].equals("IN_PROGRESS")
//                && !arr[4].equals("DONE")) {
//
//            throw new IllegalArgumentException("Неизвестный статус задачи");
//        }

        TaskStatus tS = switch (arr[4]) {
            case "READY" -> TaskStatus.READY;
            case "IN_PROGRESS" -> TaskStatus.IN_PROGRESS;
            case "DONE" -> TaskStatus.DONE;
            default -> throw new TaskValidationException(
                    "status",
                    "Неизвестный статус задачи"
            );
        };

        return new Task(arr[0], arr[1], arr[2], hours, tS);
    }

}
