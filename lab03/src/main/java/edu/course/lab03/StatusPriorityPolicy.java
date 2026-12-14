package edu.course.lab03;

public class StatusPriorityPolicy implements PriorityPolicy {
    @Override
    public int calculatePriority(ProjectTask task) {
        if (task.isUrgent()) {
            return 100;
        } else {
            return 1;
        }
    }
}