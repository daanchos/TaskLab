package taskLab.repository;

import taskLab.model.Task;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class TaskRepository implements Repository {
    private HashMap<Integer, Task> taskList = new HashMap<>();
    @Override
    public Task save(int id, Task task) {
        return taskList.put(id , task);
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
    public StringBuilder print() {
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (Task task : taskList.values()) {
            sb.append(count + ". [Name: " + task.getName() +
                    ", description: " + task.getDescription() +
                    ", Status: " + task.getStatus().getDisplayName() + "]\n"
            );
            count++;
        }
        return sb;
    }
    public Task getTask(int i) {
        return taskList.get(i);
    }
}
