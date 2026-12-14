package edu.course.lab03;

public class ProjectTask {
    private String title;
    private int effort;
    private boolean isUrgent;

    public ProjectTask(String title, int effort, boolean isUrgent) {
        this.title = title;
        this.effort = effort;
        this.isUrgent = isUrgent;
    }

    public int getEffort() {
        return effort;
    }

    public boolean isUrgent() {
        return isUrgent;
    }4

    public String getTitle() {
        return title;
    }
}