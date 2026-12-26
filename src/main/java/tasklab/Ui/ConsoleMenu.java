package tasklab.Ui;

import tasklab.model.Task;
import tasklab.service.TaskService;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class ConsoleMenu {
    private TaskService taskService;

    public ConsoleMenu(TaskService taskService) {
        this.taskService = taskService;
    }

    public void print() {
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (Task task : taskService.getAllTasks()) {
            sb.append(count + ". [Name: " + task.getName() +
                    ", description: " + task.getDescription() +
                    ", Status: " + task.getStatus().getDisplayName() +
                    ", ID: " + task.getId() + "]\n"
            );
            count++;
        }
        System.out.println(sb);
    }

    public int positionToId(int num) {
        return taskService.getAllTasks().get(num - 1).getId();
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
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
                    } catch (IllegalArgumentException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "2" -> {
                    try {
                        System.out.println("Choose which task to delete:");
                        print();
                        int num = Integer.parseInt(scanner.nextLine());
                        taskService.deleteTask(positionToId(num));
                        print();
                    } catch (IllegalStateException | NoSuchElementException e) {
                        System.out.println(e.getMessage());
                    }
                }
                case "3" -> {
                    if (taskService.getAllTasks().isEmpty()) {
                        System.out.println("Your task list is empty!");
                    } else {
                        print();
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
                                    print();
                                    int completeInput = Integer.parseInt(scanner.nextLine());
                                    taskService.completeTask(positionToId(completeInput));
                                } catch (IllegalStateException | NoSuchElementException e) {
                                    System.out.println(e.getMessage());
                                }
                            }
                            case "2" -> {
                                try {
                                    System.out.println("Choose which task to delete:");
                                    print();
                                    int num = Integer.parseInt(scanner.nextLine());
                                    taskService.deleteTask(positionToId(num));
                                    print();
                                } catch (IllegalStateException | NoSuchElementException e) {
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
                case "4" -> {
                    System.out.println("Goodbye");
                    return;

                }
                default -> {
                    System.out.println("Choose correct option!");
                }
            }
        }
    }
}

