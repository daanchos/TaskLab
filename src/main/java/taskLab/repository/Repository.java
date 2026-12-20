package taskLab.repository;

import taskLab.model.Task;
import java.util.List;
import java.util.Optional;

public interface Repository {
    void save(Task task);
    List<Task> findAll();
}
