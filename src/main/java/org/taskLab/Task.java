package org.taskLab;

public class Task {
    private String name;
    private String description;
    private boolean isDone = false;

    public Task(String name, String description, boolean isDone) {
        this.name = name;
        this.description = description;
        this.isDone = isDone;
    }


}
