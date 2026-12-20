package taskLab.repository;

import taskLab.model.Task;

import java.util.ArrayList;
import java.util.List;

public class TaskRepository implements Repository {
    private List<Task> taskList = new ArrayList<>();
    @Override
    public void save(Task task) {
        taskList.add(task);
    }
    @Override
    public List<Task> findAll() {
        return taskList;
    }
    public StringBuilder print() {
        StringBuilder sb = new StringBuilder();
        for (Task task : taskList) {
            sb.append("[Name: " + task.getName() +
                    ", description: " + task.getDescription() +
                    ", Status: " + task.getStatus().getDisplayName() + "]"
            );
        }
        return sb;
    }
}
