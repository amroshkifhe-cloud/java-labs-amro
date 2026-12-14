package edu.course.lab06;

import java.util.*;

public class TaskAnalytics {

    // 1. Count tasks by status using Map
    public Map<String, Integer> countByStatus(List<ProjectTask> tasks) {
        Map<String, Integer> map = new HashMap<>();
        for (ProjectTask task : tasks) {
            String status = task.getStatus();
            map.put(status, map.getOrDefault(status, 0) + 1);
        }
        return map;
    }

    // 2. Unique categories using Set
    public Set<String> uniqueCategories(List<ProjectTask> tasks) {
        Set<String> set = new HashSet<>();
        for (ProjectTask task : tasks) {
            set.add(task.getCategory());
        }
        return set;
    }

    // 3. New list sorted by estimatedHours then by id (does not modify original)
    public List<ProjectTask> sortedTasks(List<ProjectTask> tasks) {
        List<ProjectTask> copy = new ArrayList<>(tasks);
        copy.sort(new Comparator<ProjectTask>() {
            @Override
            public int compare(ProjectTask a, ProjectTask b) {
                int hoursCompare = Integer.compare(a.getEstimatedHours(), b.getEstimatedHours());
                if (hoursCompare != 0) {
                    return hoursCompare;
                }
                return a.getId().compareTo(b.getId());
            }
        });
        return copy;
    }
}