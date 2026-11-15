package edu.course.lab04;

import java.util.Objects;

public class MutableIssueId {
    public String projectCode;
    public int number;

    public MutableIssueId(String projectCode, int number) {
        this.projectCode = projectCode;
        this.number = number;
    }

    @Override
    public boolean equals(Object obj) {
        if (!(obj instanceof MutableIssueId)) return false;

        MutableIssueId other = (MutableIssueId) obj;

        return number == other.number
                && projectCode.equals(other.projectCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(projectCode, number);
    }
}