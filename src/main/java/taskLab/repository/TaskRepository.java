package taskLab.repository;

import taskLab.model.Task;

import java.util.HashMap;

public class TaskRepository implements Repository {
    private HashMap<Integer, Task> taskList = new HashMap<>();
    @Override
    public void save(int id, Task task) {
        taskList.put(id , task);
    }
    @Override
    public HashMap<Integer, Task> findAll() {
        return taskList;
    }
    public StringBuilder print() {
        StringBuilder sb = new StringBuilder();
        for (Task task : taskList.values()) {
            sb.append("[Name: " + task.getName() +
                    ", description: " + task.getDescription() +
                    ", Status: " + task.getStatus().getDisplayName() + "]\n"
            );
        }
        return sb;
    }
}
