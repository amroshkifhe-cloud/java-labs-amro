package edu.course.lab07;

import org.junit.jupiter.api.Test;
import java.util.*;
import static org.junit.jupiter.api.Assertions.*;

public class Lab07Test {

    // --- Preparatory Task Test ---
    @Test
    void preparatoryTaskWorksAndOriginalUnchanged() {
        List<String> original = new ArrayList<>(List.of("java", "", "git", "maven", "api"));
        List<String> copy = new ArrayList<>(original);

        List<String> result = original.stream()
                .filter(s -> !s.isEmpty())
                .map(String::toUpperCase)
                .sorted(Comparator.comparingInt(String::length).thenComparing(String::compareTo))
                .toList();

        assertEquals(List.of("API", "GIT", "JAVA", "MAVEN"), result);
        assertEquals(copy, original); // Original unchanged
    }

    // --- DataAnalytics Tests ---
    @Test
    void filterByStatusEmptyList() {
        DataAnalytics analytics = new DataAnalytics();
        assertTrue(analytics.filterByStatus(List.of(), "READY").isEmpty());
    }

    @Test
    void filterByStatusSingleElement() {
        DataAnalytics analytics = new DataAnalytics();
        ProjectTask t = new ProjectTask("T1", "Task 1", "backend", 5, "READY");
        assertEquals(1, analytics.filterByStatus(List.of(t), "READY").size());
    }

    @Test
    void normalizedCategoriesWork() {
        DataAnalytics analytics = new DataAnalytics();
        List<ProjectTask> tasks = List.of(
                new ProjectTask("T1", "A", " backend ", 5, "READY"),
                new ProjectTask("T2", "B", "frontend", 3, "DONE"),
                new ProjectTask("T3", "C", "BACKEND", 8, "READY")
        );
        List<String> result = analytics.normalizedCategories(tasks);
        assertEquals(List.of("BACKEND", "FRONTEND"), result);
    }

    @Test
    void countByCategoryWorks() {
        DataAnalytics analytics = new DataAnalytics();
        List<ProjectTask> tasks = List.of(
                new ProjectTask("T1", "A", "backend", 5, "READY"),
                new ProjectTask("T2", "B", "frontend", 3, "DONE"),
                new ProjectTask("T3", "C", "backend", 8, "READY")
        );
        Map<String, Long> counts = analytics.countByCategory(tasks);
        assertEquals(2L, counts.get("backend"));
        assertEquals(1L, counts.get("frontend"));
    }

    @Test
    void findMaxHoursTaskReturnsEmptyWhenListEmpty() {
        DataAnalytics analytics = new DataAnalytics();
        assertTrue(analytics.findMaxHoursTask(List.of()).isEmpty());
    }

    @Test
    void findMaxHoursTaskWorks() {
        DataAnalytics analytics = new DataAnalytics();
        List<ProjectTask> tasks = List.of(
                new ProjectTask("T1", "A", "backend", 5, "READY"),
                new ProjectTask("T2", "B", "frontend", 8, "DONE")
        );
        Optional<ProjectTask> result = analytics.findMaxHoursTask(tasks);
        assertTrue(result.isPresent());
        assertEquals("T2", result.get().getId());
    }

    @Test
    void sortedByHoursAndIdWorks() {
        DataAnalytics analytics = new DataAnalytics();
        List<ProjectTask> tasks = List.of(
                new ProjectTask("T2", "A", "backend", 5, "READY"),
                new ProjectTask("T1", "B", "frontend", 5, "DONE"),
                new ProjectTask("T3", "C", "backend", 8, "READY")
        );
        List<ProjectTask> result = analytics.sortedByHoursAndId(tasks);
        assertEquals("T1", result.get(0).getId());
        assertEquals("T2", result.get(1).getId());
        assertEquals("T3", result.get(2).getId());
    }

    @Test
    void originalListIsNotModified() {
        DataAnalytics analytics = new DataAnalytics();
        List<ProjectTask> original = new ArrayList<>(List.of(
                new ProjectTask("T2", "A", "backend", 5, "READY"),
                new ProjectTask("T1", "B", "frontend", 5, "DONE")
        ));
        List<ProjectTask> copy = new ArrayList<>(original);
        analytics.sortedByHoursAndId(original);
        assertEquals(copy, original);
    }
}