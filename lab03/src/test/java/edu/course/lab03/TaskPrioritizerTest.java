package edu.course.lab03;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskPrioritizerTest {

    @Test
    void usesEffortPolicy() {
        ProjectTask taskA = new ProjectTask("Task A", 5, false);
        ProjectTask taskB = new ProjectTask("Task B", 10, false);
        
        TaskPrioritizer prioritizer = new TaskPrioritizer(new EffortPriorityPolicy());
        ProjectTask result = prioritizer.getHigherPriorityTask(taskA, taskB);
        
        assertEquals("Task B", result.getTitle());
    }

    @Test
    void usesStatusPolicy() {
        ProjectTask taskA = new ProjectTask("Task A", 5, true);
        ProjectTask taskB = new ProjectTask("Task B", 10, false);
        
        TaskPrioritizer prioritizer = new TaskPrioritizer(new StatusPriorityPolicy());
        ProjectTask result = prioritizer.getHigherPriorityTask(taskA, taskB);
        
        assertEquals("Task A", result.getTitle());
    }
}