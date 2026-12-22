package taskLab.repository;

import taskLab.model.Task;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public interface Repository {
    Task save(int id, Task task);
    List<Task> findAll();
    Task findById(int id);
    Task delete(int id);
}
