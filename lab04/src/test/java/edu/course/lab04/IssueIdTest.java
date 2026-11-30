package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IssueIdTest {

    @Test
    void equalIdsShouldBeEqual() {
        IssueId first = new IssueId("PHONEVR", 101);
        IssueId second = new IssueId("PHONEVR", 101);

        assertEquals(first, second);
    }

    @Test
    void equalIdsShouldHaveSameHashCode() {
        IssueId first = new IssueId("PHONEVR", 101);
        IssueId second = new IssueId("PHONEVR", 101);

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void differentProjectCodesShouldNotBeEqual() {
        IssueId first = new IssueId("PHONEVR", 101);
        IssueId second = new IssueId("JAVA", 101);

        assertNotEquals(first, second);
    }

    @Test
    void differentNumbersShouldNotBeEqual() {
        IssueId first = new IssueId("PHONEVR", 101);
        IssueId second = new IssueId("PHONEVR", 102);

        assertNotEquals(first, second);
    }

    @Test
    void equalsShouldReturnFalseForNull() {
        IssueId id = new IssueId("PHONEVR", 101);

        assertNotEquals(null, id);
    }

    @Test
    void equalsShouldReturnFalseForDifferentType() {
        IssueId id = new IssueId("PHONEVR", 101);

        assertNotEquals("PHONEVR-101", id);
    }
}