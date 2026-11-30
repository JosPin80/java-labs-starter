package edu.course.lab04;

import java.util.Objects;

public class IssueId {
    private final String projectCode;
    private final int number;

    public IssueId(String projectCode, int number) {
        this.projectCode = Objects.requireNonNull(projectCode);
        this.number = number;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (!(obj instanceof IssueId)) return false;

        IssueId other = (IssueId) obj;

        return projectCode.equals(other.projectCode) && number == other.number;
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectCode, number);
    }
}
