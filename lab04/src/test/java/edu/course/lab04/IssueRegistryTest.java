package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IssueRegistryTest {

    private ProjectTask createTask(String id, String title) {
        return new ProjectTask(
                id,
                title,
                ProjectTask.TaskStatus.TODO,
                5
        );
    }

    @Test
    void emptyRegistryShouldHaveZerosizeTask() {
        IssueRegistry registry = new IssueRegistry();

        assertEquals(0, registry.sizeTask());
    }

    @Test
    void shouldAddAndGetTask() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("PHONEVR", 101);
        ProjectTask task = createTask("1", "Fix tracking");

        registry.addOrReplace(id, task);

        assertSame(task, registry.getTask(id));
        assertEquals(1, registry.sizeTask());
    }

    @Test
    void shouldFindTaskUsingEqualButDifferentId() {
        IssueRegistry registry = new IssueRegistry();

        IssueId firstId = new IssueId("PHONEVR", 101);
        IssueId secondId = new IssueId("PHONEVR", 101);

        ProjectTask task = createTask("1", "Fix tracking");

        registry.addOrReplace(firstId, task);

        assertNotSame(firstId, secondId);
        assertEquals(firstId, secondId);
        assertSame(task, registry.getTask(secondId));
    }

    @Test
    void addingTaskWithEqualIdShouldReplaceOldTask() {
        IssueRegistry registry = new IssueRegistry();

        IssueId firstId = new IssueId("PHONEVR", 101);
        IssueId secondId = new IssueId("PHONEVR", 101);

        ProjectTask firstTask = createTask("1", "Old task");
        ProjectTask secondTask = createTask("2", "New task");

        registry.addOrReplace(firstId, firstTask);
        registry.addOrReplace(secondId, secondTask);

        assertSame(secondTask, registry.getTask(firstId));
        assertEquals(1, registry.sizeTask());
    }

    @Test
    void differentIdsWithSameHashCodeShouldBeStoredSeparately() {
        IssueRegistry registry = new IssueRegistry();

        IssueId firstId = new IssueId("Aa", 1);
        IssueId secondId = new IssueId("BB", 1);

        ProjectTask firstTask = createTask("1", "First task");
        ProjectTask secondTask = createTask("2", "Second task");

        assertEquals(firstId.hashCode(), secondId.hashCode());
        assertNotEquals(firstId, secondId);

        registry.addOrReplace(firstId, firstTask);
        registry.addOrReplace(secondId, secondTask);

        assertSame(firstTask, registry.getTask(firstId));
        assertSame(secondTask, registry.getTask(secondId));
        assertEquals(2, registry.sizeTask());
    }

    @Test
    void shouldCheckWhetherTaskExists() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("PHONEVR", 101);
        ProjectTask task = createTask("1", "Fix tracking");

        assertFalse(registry.containsTask(id));

        registry.addOrReplace(id, task);

        assertTrue(registry.containsTask(id));
    }

    @Test
    void shouldRemoveTaskAndReturnIt() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("PHONEVR", 101);
        ProjectTask task = createTask("1", "Fix tracking");

        registry.addOrReplace(id, task);

        ProjectTask removedTask = registry.removeTask(id);

        assertSame(task, removedTask);
        assertNull(registry.getTask(id));
        assertFalse(registry.containsTask(id));
        assertEquals(0, registry.sizeTask());
    }

    @Test
    void removingMissingTaskShouldReturnNull() {
        IssueRegistry registry = new IssueRegistry();

        IssueId id = new IssueId("PHONEVR", 101);

        assertNull(registry.removeTask(id));
        assertEquals(0, registry.sizeTask());
    }
}