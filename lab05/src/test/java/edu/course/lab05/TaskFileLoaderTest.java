
package edu.course.lab05;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TaskFileLoaderTest {

    @TempDir
    Path tempDir;

    private Path createFile(List<String> lines) throws IOException {
        Path file = tempDir.resolve("tasks.txt");
        Files.write(file, lines, StandardCharsets.UTF_8);
        return file;
    }

    private final TaskFileLoader loader = new TaskFileLoader();

    private List<String> validHeader() {
        return List.of(
                "id;title;category;estimatedHours;status"
        );
    }

    @Test
    void shouldLoadValidTasks() throws IOException {
        Path file = createFile(List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Prepare release;backend;8;READY",
                "T-102;Fix bug;testing;4;DONE"
        ));

        LoadResult result = loader.load(file);

        assertEquals(2, result.getTasks().size());
        assertTrue(result.getErrors().isEmpty());
        assertEquals("T-101", result.getTasks().get(0).getId());
    }

    @Test
    void shouldReadUnicode() throws IOException {
        Path file = createFile(List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Разработка приложения;backend;8;READY"
        ));

        LoadResult result = loader.load(file);

        assertEquals("Разработка приложения",
                result.getTasks().get(0).getTitle());
    }

    @Test
    void shouldDetectEmptyTitle() throws IOException {
        Path file = createFile(List.of(
                "id;title;category;estimatedHours;status",
                "T-101;;backend;8;READY"
        ));

        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("title", result.getErrors().get(0).getField());
    }

    @Test
    void shouldDetectInvalidHours() throws IOException {
        Path file = createFile(List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Prepare release;backend;abc;READY"
        ));

        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("estimatedHours",
                result.getErrors().get(0).getField());
    }

    @Test
    void shouldDetectUnknownStatus() throws IOException {
        Path file = createFile(List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Prepare release;backend;8;WAITING"
        ));

        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
        assertEquals("status", result.getErrors().get(0).getField());
    }

    @Test
    void shouldDetectWrongNumberOfFields() throws IOException {
        Path file = createFile(List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Prepare release;backend;8"
        ));

        LoadResult result = loader.load(file);

        assertEquals(1, result.getErrors().size());
    }

    @Test
    void shouldContinueAfterInvalidRecord() throws IOException {
        Path file = createFile(List.of(
                "id;title;category;estimatedHours;status",
                "T-101;Prepare release;backend;8;READY",
                "T-102;Fix bug;backend;abc;DONE",
                "T-103;Test app;testing;4;READY"
        ));

        LoadResult result = loader.load(file);

        assertEquals(2, result.getTasks().size());
        assertEquals(1, result.getErrors().size());
        assertEquals("T-103", result.getTasks().get(1).getId());
    }

    @Test
    void shouldThrowDataLoadingExceptionForMissingFile() {
        Path file = tempDir.resolve("missing.txt");

        DataLoadingException exception = assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );

        assertNotNull(exception.getCause());
    }

    @Test
    void shouldRejectEmptyFile() throws IOException {
        Path file = createFile(List.of());

        assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );
    }

    @Test
    void shouldRejectInvalidHeader() throws IOException {
        Path file = createFile(List.of(
                "id;name;category;estimatedHours;status",
                "T-101;Prepare release;backend;8;READY"
        ));

        assertThrows(
                DataLoadingException.class,
                () -> loader.load(file)
        );
    }
}
