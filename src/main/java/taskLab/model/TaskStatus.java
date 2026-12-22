package taskLab.model;

public enum TaskStatus {
    DONE("Done"),
    IN_PROGRESS("In progress"),
    CANCELLED("Cancelled");
    private final String displayName;

    TaskStatus(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}
