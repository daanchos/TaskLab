package taskLab;

import taskLab.repository.TaskRepository;
import taskLab.service.TaskService;

import java.util.NoSuchElementException;
import java.util.Scanner;

public class TaskLab {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskRepository taskRepository = new TaskRepository();
        TaskService taskService = new TaskService(taskRepository);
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
                    try {
                        System.out.print("Name: ");
                        String name = scanner.nextLine();
                        while (name.isBlank()) {
                            System.out.println("Name cannot be empty!");
                            System.out.print("Name: ");
                            name = scanner.nextLine();
                        }
                        System.out.print("Description (optional) :");
                        String description = scanner.nextLine();
                        taskService.addTask(id, name, description);
                        id++;
                    }
                    catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "2" -> {
                    try {
                        System.out.println("Choose which task to delete: \n" + taskRepository.print());
                        int num = Integer.parseInt(scanner.nextLine());
                        taskService.deleteTask(taskRepository.getTask(num));
                        System.out.println(taskRepository.print());
                    }
                    catch (IllegalArgumentException | NoSuchElementException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "3" -> {
                    System.out.println(taskRepository.print());
                }
            }
        }

    }
}
