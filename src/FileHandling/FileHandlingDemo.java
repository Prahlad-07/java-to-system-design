/**
 * @author Prahlad Yadav
 * @version 1.0
 * @since 2026-02-14
 */
package FileHandling;

/*
 * Topic: File handling with java.nio.file.
 * Important 1: `Path` describes the file location and `Files` performs common file operations.
 * Important 2: Try-catch is necessary because file operations may fail at runtime for many reasons.
 */
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class FileHandlingDemo {
    public static void main(String[] args) {
        try {
            Path tempFile = Files.createTempFile("java-study-", ".txt");
            Files.write(tempFile, List.of("Java", "System Design", "Collections"));

            List<String> lines = Files.readAllLines(tempFile);
            System.out.println("File path: " + tempFile);
            System.out.println("File content: " + lines);

            Files.deleteIfExists(tempFile);
        } catch (IOException exception) {
            System.out.println("File handling failed: " + exception.getMessage());
        }
    }
}
