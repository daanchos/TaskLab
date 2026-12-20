package taskLab.model;

import taskLab.TaskStatus;

public class Task {
    private String name;
    private TaskStatus status = TaskStatus.IN_PROGRESS;
    private boolean isDone = false;

    public Task(String name, TaskStatus status, boolean isDone) {
        this.name = name;
        this.status = status;
        this.isDone = isDone;
    }


}
