package taskLab.service;

import taskLab.model.TaskStatus;
import taskLab.model.Task;
import taskLab.repository.Repository;

import java.util.NoSuchElementException;

/*
 * BUSINESS LOGIC layer.
 * Responsibilities:
 *   - validate data (blank name, empty description -> default value)
 *   - the rules of the app: what "complete" or "delete" means, what is an error
 *   - generate ids / create Task objects
 * Rules:
 *   - depends ONLY on the Repository interface, never on a concrete class
 *   - uses only methods that exist in Repository (findAll, findById, save, delete)
 *   - does not read from the console and does not print
 *   - throws exceptions for invalid situations; the UI decides how to show them
 * Hint: to change a task, find it (findById), change its fields, then save it back.
 */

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
        return repository.save(task);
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
    public Task completeTask(int id, TaskStatus status) {
        Task newTask = repository.findById(id);
        newTask.setStatus(status);
        return repository.save(newTask);
    }
}
