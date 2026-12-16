package edu.course.lab03;

public class TaskPrioritizer {
    private PriorityPolicy policy;

    public TaskPrioritizer(PriorityPolicy policy) {
        this.policy = policy;
    }

    public ProjectTask getHigherPriorityTask(ProjectTask task1, ProjectTask task2) {
        int priority1 = policy.calculatePriority(task1);
        int priority2 = policy.calculatePriority(task2);

        if (priority1 >= priority2) {
            return task1;
        } else {
            return task2;
        }
    }
}