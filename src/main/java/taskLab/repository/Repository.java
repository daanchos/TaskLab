package taskLab.repository;

import taskLab.model.Task;

import java.util.List;

/*
 * STORAGE CONTRACT: what any storage must be able to do, not how.
 * Rules:
 *   - use general types in signatures (List, Optional), never HashMap or other concrete classes
 *   - only CRUD-like methods: save, findAll, findById, delete
 *   - no business logic and no printing here
 *   - if the service needs a new capability, add the method HERE first, then implement it in every class that implements this interface
 * Think: a file storage must be able to implement this without changes to the service.
 */

public interface Repository {
    Task save(Task task);
    List<Task> findAll();
    Task findById(int id);
    Task delete(int id);
}
