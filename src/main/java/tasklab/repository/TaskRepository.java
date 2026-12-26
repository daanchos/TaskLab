package tasklab.repository;

import tasklab.model.Task;

import java.util.*;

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
    protected LinkedHashMap<Integer, Task> taskList = new LinkedHashMap<>();
    protected int maxId = 1;

    @Override
    public Task save(Task task) {
        if (task.getId() == 0) {
            task.setId(maxId);
            maxId++;
        }
        taskList.put(task.getId(), task);
        return taskList.get(task.getId());
    }

    @Override
    public void delete(int id) {
        taskList.remove(id);
    }

    @Override
    public List<Task> findAll() {
        return new ArrayList<>(taskList.values());
    }

    @Override
    public Task findById(int id) {
        if (taskList.containsKey(id)) {
            return taskList.get(id);
        }
        else {
            throw new NoSuchElementException("No element with this id: " + id);
        }
    }
}
