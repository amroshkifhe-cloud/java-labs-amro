package edu.course.lab05;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class TaskFileLoader {

    public LoadResult load(Path filePath) {
        List<ProjectTask> validTasks = new ArrayList<>();
        List<ValidationError> errors = new ArrayList<>();

        List<String> lines;
        try {
            lines = Files.readAllLines(filePath, StandardCharsets.UTF_8);
        } catch (IOException e) {
            throw new DataLoadingException("Cannot read " + filePath, e);
        }

        if (lines.isEmpty()) {
            return new LoadResult(validTasks, errors);
        }

        // 1. Check header
        String expectedHeader = "id;title;category;estimatedHours;status";
        if (!lines.get(0).trim().equals(expectedHeader)) {
            errors.add(new ValidationError(1, "header", "Invalid header format"));
            return new LoadResult(validTasks, errors);
        }

        // 2. Parse lines
        for (int i = 1; i < lines.size(); i++) {
            String line = lines.get(i);
            if (line.trim().isEmpty()) continue; 

            int lineNumber = i + 1;
            String[] parts = line.split(";", -1);

            if (parts.length != 5) {
                errors.add(new ValidationError(lineNumber, "row", "Expected 5 fields, got " + parts.length));
                continue;
            }

            try {
                String id = parts[0].trim();
                String title = parts[1].trim();
                String category = parts[2].trim();
                String hoursStr = parts[3].trim();
                String status = parts[4].trim();

                if (id.isEmpty() || title.isEmpty() || category.isEmpty()) {
                    errors.add(new ValidationError(lineNumber, "field", "Fields cannot be empty"));
                    continue;
                }

                int hours = Integer.parseInt(hoursStr);
                if (hours < 0) {
                    errors.add(new ValidationError(lineNumber, "estimatedHours", "Hours cannot be negative"));
                    continue;
                }

                if (!status.equals("READY") && !status.equals("IN_PROGRESS") && !status.equals("DONE")) {
                    errors.add(new ValidationError(lineNumber, "status", "Unknown status: " + status));
                    continue;
                }

                validTasks.add(new ProjectTask(id, title, category, hours, status));

            } catch (NumberFormatException e) {
                errors.add(new ValidationError(lineNumber, "estimatedHours", "Invalid number format"));
            }
        }

        return new LoadResult(validTasks, errors);
    }
}