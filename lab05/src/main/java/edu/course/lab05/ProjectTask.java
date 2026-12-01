package edu.course.lab05;

public class ProjectTask {
    private String id;
    private String title;
    private String category;
    private int estimatedHours;
    private String status;

    public ProjectTask(String id, String title, String category, int estimatedHours, String status) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.estimatedHours = estimatedHours;
        this.status = status;
    }

    // Getters
    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public int getEstimatedHours() { return estimatedHours; }
    public String getStatus() { return status; }
}