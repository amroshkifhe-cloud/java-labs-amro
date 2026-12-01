package edu.course.lab05;

import java.util.List;

public final class LoadResult {
    private final List<ProjectTask> validTasks;
    private final List<ValidationError> errors;

    public LoadResult(List<ProjectTask> validTasks, List<ValidationError> errors) {
        this.validTasks = validTasks;
        this.errors = errors;
    }

    public List<ProjectTask> getValidTasks() { return validTasks; }
    public List<ValidationError> getErrors() { return errors; }
}