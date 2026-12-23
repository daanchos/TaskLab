package taskLab.repository;

import taskLab.model.Task;
import taskLab.model.TaskStatus;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/*
 * IN-MEMORY implementation of Repository (backed by a Map inside).
 * Rules:
 *   - the Map is a private detail: never return it, return copies (new ArrayList<>(...))
 *   - only stores and returns Task objects: no printing, no status rules
 *   - every public method must come from the Repository interface (@Override)
 *   - methods like print() or mark() do not belong here: move them to UI / service
 * Next step idea: a second implementation (FileTaskRepository) with the same interface.
 */
public class TaskRepository implements Repository {
    private HashMap<Integer, Task> taskList = new HashMap<>();
    @Override
    public Task save(Task task) {
        return taskList.put(task.getId(), task);
    }
    @Override
    public Task delete(int id) {
        return taskList.remove(id);
    }
    @Override
    public List<Task> findAll() {
        return new ArrayList<>(taskList.values());
    }
    @Override
    public Task findById(int id) {
        return  taskList.get(id);
    }
    public Task getTask(int i) {
        return taskList.get(i);
    }
    public void mark(int id, TaskStatus status) {
        taskList.get(id).setStatus(status);
    }
}
