package taskLab;

import taskLab.model.Task;
import taskLab.model.TaskStatus;
import taskLab.repository.TaskRepository;
import taskLab.service.TaskService;
import java.util.NoSuchElementException;
import java.util.Scanner;

/*
 * ENTRY POINT + CONSOLE MENU (UI layer).
 * Responsibilities:
 *   - read user input and print output
 *   - convert input (String -> int, etc.) and catch exceptions to show messages
 * Rules:
 *   - talk ONLY to TaskService. Never create or call the repository here
 *     (the only exception: creating it once to pass into the service)
 *   - no business logic here (no status changes, no id generation, no storage details)
 *   - formatting of tasks for the screen (the old print()) belongs here, built from the List<Task> that the service returns
 * TODO ideas: move the menu out of main into its own class; main should only wire things together.
 */

public class TaskLab {
    public static void print(TaskService taskList) {
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (Task task : taskList.getAllTasks()) {
            sb.append(count + ". [Name: " + task.getName() +
                    ", description: " + task.getDescription() +
                    ", Status: " + task.getStatus().getDisplayName() +
                    ", ID: " + task.getId() + "]\n"
            );
            count++;
        }
        System.out.println(sb);
    }
    public static int positionToId(TaskService taskService, int num) {
        return taskService.getAllTasks().get(num - 1).getId();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        TaskRepository taskRepository = new TaskRepository();
        TaskService taskService = new TaskService(taskRepository);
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
                        taskService.addTask(name, description);
                    }
                    catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "2" -> {
                    try {
                        System.out.println("Choose which task to delete:");
                        print(taskService);
                        int num = Integer.parseInt(scanner.nextLine());
                        taskService.deleteTask(positionToId(taskService, num));
                        print(taskService);
                    }
                    catch (IllegalStateException | NoSuchElementException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "3" -> {
                    if (taskService.getAllTasks().isEmpty()) {
                        System.out.println("Your task list is empty!");
                    }
                    else {
                        print(taskService);
                        System.out.println("""
                                What do you want to do?
                                1.Mark the task as completed
                                2.Delete the task
                                3.Back
                                """);
                        String input3 = scanner.nextLine();
                        switch (input3) {
                            case "1" -> {
                                try {
                                    System.out.println("Which task do you to complete?");
                                    print(taskService);
                                    int completeInput = Integer.parseInt(scanner.nextLine());
                                    taskService.completeTask(positionToId(taskService, completeInput));
                                }
                                catch (IllegalStateException | NoSuchElementException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case "3" -> {
                            }
                            default -> {
                                System.out.println("Choose correct option!");
                            }
                        }
                    }
                }
                default -> {
                    System.out.println("Choose correct option!");
                }
            }
        }

    }
}
