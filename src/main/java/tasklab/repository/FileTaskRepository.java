package tasklab.repository;

import tasklab.model.Task;
import tasklab.model.TaskStatus;
import tasklab.service.TaskService;

import java.io.*;
import java.util.Collections;

public class FileTaskRepository extends TaskRepository {

    public FileTaskRepository() {
        try {
            loadFromFile();
            loadId();
        }
        catch (IOException e) {
            System.out.println("Load Error");
        }
    }

    private void saveToFile() throws IOException {
        try(FileWriter writer = new FileWriter("src/main/java/tasklab/data/save.txt")) {
            for (Task newTask : taskList.values() ) {
                writer.write(newTask.getId() + ", " + newTask.getName() + ", " + newTask.getDescription() + ", " + newTask.getStatus() + "\n");
            }
            System.out.println("Success!");
        }
        catch (IOException e) {
            throw new IOException("Error");
        }
    }

    private void loadFromFile() throws IOException {
        try(BufferedReader reader = new BufferedReader(new FileReader("src/main/java/tasklab/data/save.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(", ");
                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                String description = parts[2].trim();
                TaskStatus status = TaskStatus.valueOf(parts[3].trim());
                Task task = new Task(name, description, status);
                task.setId(id);
                taskList.put(id, task);
            }
        }
    }

    private void saveId() {
        try(FileWriter writer = new FileWriter("src/main/java/tasklab/data/id.txt")) {
            writer.write(String.valueOf(maxId));
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private void loadId() {
        try(BufferedReader reader = new BufferedReader(new FileReader("src/main/java/tasklab/data/id.txt"))) {
            String line;
            if((line = reader.readLine()) != null) {
                line.trim();
                maxId = Integer.parseInt(line);
            }
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    @Override
    public Task save(Task task) {
        super.save(task);
        try {
            saveId();
            saveToFile();
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
        return super.taskList.get(task.getId());
    }

    @Override
    public void delete(int id) {
        super.delete(id);
        try {
            saveToFile();
        }
        catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
