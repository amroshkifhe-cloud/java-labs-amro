package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PreparatoryTest {

    @TempDir
    Path tempDir;

    @Test
    void testNumberFormatException() throws IOException {
        // 1. Create a temporary file with UTF-8
        Path file = tempDir.resolve("numbers.txt");
        Files.write(file, List.of("10", "bad", "20"), StandardCharsets.UTF_8);

        // 2. Read the file
        List<String> lines = Files.readAllLines(file, StandardCharsets.UTF_8);

        // 3. Parse with a loop
        assertThrows(NumberFormatException.class, () -> {
            for (String line : lines) {
                Integer.parseInt(line); // "bad" will throw an exception here
            }
        });
    }
}