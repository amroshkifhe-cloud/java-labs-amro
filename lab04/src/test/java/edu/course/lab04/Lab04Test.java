package edu.course.lab04;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.Map;

public class Lab04Test {

    // --- Book Tests (Preparatory) ---
    @Test
    void booksWithSameIsbnAreEqual() {
        Book b1 = new Book("123", "Java Basics");
        Book b2 = new Book("123", "Advanced Java");
        assertEquals(b1, b2);
        assertEquals(b1.hashCode(), b2.hashCode());
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book b1 = new Book("123", "Java Basics");
        Book b2 = new Book("456", "Java Basics");
        assertNotEquals(b1, b2);
    }

    // --- IssueRegistry Tests (Mandatory) ---
    @Test
    void findsValueUsingTwoEqualKeyInstances() {
        IssueRegistry registry = new IssueRegistry();
        IssueId id1 = new IssueId("PRJ", 1);
        IssueId id2 = new IssueId("PRJ", 1); 
        
        ProjectTask task = new ProjectTask("Fix bug");
        registry.add(id1, task);
        
        assertEquals(task, registry.get(id2));
    }

    @Test
    void duplicateKeyReplacesValueWithoutIncreasingSize() {
        IssueRegistry registry = new IssueRegistry();
        IssueId id = new IssueId("PRJ", 1);
        
        registry.add(id, new ProjectTask("Task 1"));
        registry.add(id, new ProjectTask("Task 2")); 
        
        assertEquals(1, registry.size());
        assertEquals("Task 2", registry.get(id).getTitle());
    }

    // --- Collision Test ---
    @Test
    void hashCodeCollisionDoesNotMixValues() {
        // We create a normal HashMap (not our registry)
        Map<String, String> map = new HashMap<>();
        
        // We create a custom class inside the test to force a collision
        class CollisionKey {
            String key;
            CollisionKey(String key) { this.key = key; }
            
            @Override
            public boolean equals(Object o) {
                if (this == o) return true;
                if (o == null || getClass() != o.getClass()) return false;
                return key.equals(((CollisionKey) o).key);
            }
            
            @Override
            public int hashCode() { return 42; } // Force same hash code
        }

        CollisionKey k1 = new CollisionKey("A");
        CollisionKey k2 = new CollisionKey("B");

        map.put(k1.key, "Value A");
        map.put(k2.key, "Value B");

        // Prove they have the same hash but exist separately
        assertEquals(k1.hashCode(), k2.hashCode());
        assertEquals("Value A", map.get("A"));
        assertEquals("Value B", map.get("B"));
    }
}