package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TaskFileLoaderTest {

    @TempDir
    Path tempDir;

    @Test
    void loadsValidFile() throws IOException {
        Path file = tempDir.resolve("valid.txt");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Prepare release;backend;8;READY",
                "T-102;Fix bug;frontend;4;DONE"
        ), StandardCharsets.UTF_8);

        TaskFileLoader loader = new TaskFileLoader();
        LoadResult result = loader.load(file);

        assertEquals(2, result.getValidTasks().size());
        assertEquals(0, result.getErrors().size());
        assertEquals("Prepare release", result.getValidTasks().get(0).getTitle());
    }

    @Test
    void handlesBadLinesAndKeepsGoodOnes() throws IOException {
        Path file = tempDir.resolve("mixed.txt");
        Files.write(file, List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Good task;backend;8;READY",
                "T-102;Bad task;backend;bad_number;READY", // Invalid number
                "T-103;Another task;backend;5;UNKNOWN",    // Invalid status
                "T-104;Good task 2;frontend;4;DONE"        // Valid again
        ), StandardCharsets.UTF_8);

        TaskFileLoader loader = new TaskFileLoader();
        LoadResult result = loader.load(file);

        assertEquals(2, result.getValidTasks().size()); // T-101 and T-104
        assertEquals(2, result.getErrors().size());     // Line 3 and Line 4
    }

    @Test
    void throwsExceptionWhenFileMissing() {
        Path missingFile = tempDir.resolve("does_not_exist.txt");
        TaskFileLoader loader = new TaskFileLoader();
        
        assertThrows(DataLoadingException.class, () -> loader.load(missingFile));
    }
}