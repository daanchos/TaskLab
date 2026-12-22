package taskLab.service;

import taskLab.model.TaskStatus;
import taskLab.model.Task;
import taskLab.repository.Repository;

import java.util.NoSuchElementException;

public class TaskService {
    private Repository repository;

    public TaskService(Repository repository) {
        this.repository = repository;
    }
    public Task addTask(int id, String name, String description) {
        if(name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        if(description.isBlank()) {
            description = "Empty";
        }
        Task task = new Task(id, name, description, TaskStatus.IN_PROGRESS);
        return repository.save(id, task);
    }
    public Task deleteTask(Task task) {
        if (repository.findAll().isEmpty()) {
            throw new IllegalArgumentException("Task list is empty!");
        }
        if(!repository.findAll().contains(task)) {
            throw new NoSuchElementException("There is no such task!");
        }
        return repository.delete(task.getId());
    }
}
