package taskLab;
import taskLab.model.Task;
import taskLab.repository.TaskRepository;

import java.util.List;
import java.util.Scanner;
public class TaskLab {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskRepository list = new TaskRepository();
        int id = 1;
        while (true) {
            System.out.println("""
                               Welcome to the TaskLab
                    1.Add Task
                    2.Delete Task
                    3.All Tasks
                    4.Exit
                 """);
            String input = scanner.nextLine();
            switch (input) {
                case "1" -> {
                    boolean isBlank = false;
                    System.out.print("Name: ");
                    String name = "";
                    while (!isBlank) {
                        name = scanner.nextLine();
                        if (name.isBlank()) {
                            System.out.println("Name cannot be empty!");
                        }
                        else {
                            isBlank = true;
                        }
                    }
                    System.out.print("Description (optional) :");
                    String description = scanner.nextLine();
                    if (description.isBlank()) {description = "Empty";}
                    Task newTask = new Task(id, name, description, TaskStatus.IN_PROGRESS);
                    list.save(id, newTask);
                    id++;
                }
                case "3" -> {
                    System.out.println(list.print());
                }
            }
        }

    }
}
