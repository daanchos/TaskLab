package tasklab.model;

public class Task {
    private int id;
    private final String name;
    private String description;
    private TaskStatus status = TaskStatus.IN_PROGRESS;

    public Task(String name, String description, TaskStatus status) {
        this.name = name;
        this.description = description;
        this.status = status;
    }

    public int getId() {
        return id;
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

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
    public void setId(int id) {
        this.id = id;
    }
}
