package edu.course.lab05;

public class TaskValidationException extends IllegalArgumentException {
    private String field;

    public TaskValidationException(String field, String message) {
        super(message);
        this.field = field;
    }

    public String getField() {
        return field;
    }
}
