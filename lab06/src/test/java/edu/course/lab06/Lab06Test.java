package edu.course.lab06;

import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class Lab06Test {

    // --- Box<T> Tests ---
    @Test
    void boxWorksWithStringAndInteger() {
        Box<String> stringBox = new Box<>("Hello");
        assertEquals("Hello", stringBox.get());
        stringBox.set("World");
        assertEquals("World", stringBox.get());

        Box<Integer> intBox = new Box<>(42);
        assertEquals(42, intBox.get());

        // Uncompilable line example:
        // Box<String> badBox = new Box<>("text");
        // badBox.set(123); // Compiler error: incompatible types
    }

    // --- Stack<T> Tests ---
    @Test
    void stackStartsEmpty() {
        Stack<String> stack = new Stack<>();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }

    @Test
    void stackPushPeekPopWorks() {
        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        assertEquals(20, stack.peek());
        assertEquals(2, stack.size());

        assertEquals(20, stack.pop());
        assertEquals(1, stack.size());
        assertEquals(10, stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    void stackThrowsOnEmptyPopOrPeek() {
        Stack<String> stack = new Stack<>();
        assertThrows(NoSuchElementException.class, stack::pop);
        assertThrows(NoSuchElementException.class, stack::peek);
    }

    @Test
    void stackRejectsNull() {
        Stack<String> stack = new Stack<>();
        assertThrows(IllegalArgumentException.class, () -> stack.push(null));
    }

    // --- Analytics Tests ---
    @Test
    void analyticsWorksCorrectly() {
        ProjectTask t1 = new ProjectTask("T2", "backend", 8, "READY");
        ProjectTask t2 = new ProjectTask("T1", "frontend", 5, "DONE");
        ProjectTask t3 = new ProjectTask("T3", "backend", 5, "READY");

        List<ProjectTask> tasks = List.of(t1, t2, t3);
        TaskAnalytics analytics = new TaskAnalytics();

        Map<String, Integer> counts = analytics.countByStatus(tasks);
        assertEquals(2, counts.get("READY"));
        assertEquals(1, counts.get("DONE"));

        Set<String> categories = analytics.uniqueCategories(tasks);
        assertEquals(2, categories.size());
        assertTrue(categories.contains("backend"));
        assertTrue(categories.contains("frontend"));

        List<ProjectTask> sorted = analytics.sortedTasks(tasks);
        assertEquals("T1", sorted.get(0).getId()); // 5 hours, T1
        assertEquals("T3", sorted.get(1).getId()); // 5 hours, T3
        assertEquals("T2", sorted.get(2).getId()); // 8 hours, T2

        // Original list was not modified
        assertEquals("T2", tasks.get(0).getId());
    }
}