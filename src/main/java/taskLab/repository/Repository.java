package taskLab.repository;

import taskLab.model.Task;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public interface Repository {
    void save(int id, Task task);
    HashMap<Integer, Task> findAll();
}
