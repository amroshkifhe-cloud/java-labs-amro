package edu.course.lab07;

import java.util.*;
import java.util.stream.Collectors;

public class DataAnalytics {

    // 1. Filter by status
    public List<ProjectTask> filterByStatus(List<ProjectTask> tasks, String status) {
        return tasks.stream()
                .filter(t -> t.getStatus().equals(status))
                .collect(Collectors.toList());
    }

    // 2. Sorted list of normalized categories (uppercase, trimmed, unique)
    public List<String> normalizedCategories(List<ProjectTask> tasks) {
        return tasks.stream()
                .map(t -> t.getCategory().trim().toUpperCase())
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }

    // 3. Count objects by category using groupingBy and counting
    public Map<String, Long> countByCategory(List<ProjectTask> tasks) {
        return tasks.stream()
                .collect(Collectors.groupingBy(ProjectTask::getCategory, Collectors.counting()));
    }

    // 4. Find task with max estimatedHours, return Optional
    public Optional<ProjectTask> findMaxHoursTask(List<ProjectTask> tasks) {
        return tasks.stream()
                .max(Comparator.comparingInt(ProjectTask::getEstimatedHours));
    }

    // 5. New list sorted by two keys (hours + id)
    public List<ProjectTask> sortedByHoursAndId(List<ProjectTask> tasks) {
        return tasks.stream()
                .sorted(Comparator.comparingInt(ProjectTask::getEstimatedHours)
                        .thenComparing(ProjectTask::getId))
                .collect(Collectors.toList());
    }
}