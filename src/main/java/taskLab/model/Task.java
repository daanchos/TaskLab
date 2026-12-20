package taskLab.model;

import taskLab.TaskStatus;

public class Task {
    private String id;
    private String name;
    private String description;
    private TaskStatus status = TaskStatus.IN_PROGRESS;

    public Task(String id, String name, String description, TaskStatus status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public TaskStatus getStatus() {
        return status;
    }
}
