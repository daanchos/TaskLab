package tasklab;

import tasklab.Ui.ConsoleMenu;
import tasklab.repository.FileTaskRepository;
import tasklab.service.TaskService;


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
    public static void main(String[] args) {
        FileTaskRepository fileTaskRepository = new FileTaskRepository();
        TaskService taskService = new TaskService(fileTaskRepository);
        ConsoleMenu consoleMenu = new ConsoleMenu(taskService);
        consoleMenu.start();
    }
}
