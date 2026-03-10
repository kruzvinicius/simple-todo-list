package view;

import model.Task;
import service.TaskService;

import java.util.List;
import java.util.Scanner;
import java.util.logging.*;

public class Menu {
    private static final Logger LOGGER = Logger.getLogger(Menu.class.getName());
    private final TaskService taskService;
    private final Scanner scanner;

    static {
        LOGGER.setUseParentHandlers(false);
        ConsoleHandler handler = new ConsoleHandler();

        handler.setFormatter(new SimpleFormatter() {
            @Override
            public synchronized String format(LogRecord lr) {
                return lr.getMessage() + System.lineSeparator();
            }
        });
        LOGGER.addHandler(handler);
    }

    public Menu(TaskService taskService, Scanner scanner) {
        this.taskService = taskService;
        this.scanner = scanner;
    }

    public void start() {
        boolean running = true;
        while (running) {
            LOGGER.info("\n==== TO-DO LIST ====");
            LOGGER.info("1. Add Task");
            LOGGER.info("2. List Tasks");
            LOGGER.info("3. Update Status");
            LOGGER.info("4. Remove Task");
            LOGGER.info("5. Search Task");
            LOGGER.info("0. Save and Exit");
            LOGGER.info("Enter choice: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException _) {
                LOGGER.warning("Invalid input. Please enter a number.");
                continue;
            }

            switch (choice) {
                case 1 -> addTask();
                case 2 -> listTasks();
                case 3 -> statusTask();
                case 4 -> removeTask();
                case 5 -> searchTasks();
                case 0 -> {
                    LOGGER.info("Saving and exiting...");
                    taskService.saveTasks();
                    running = false;
                }
                default -> LOGGER.warning("Invalid choice.");
            }
        }
    }

    private void addTask() {
        LOGGER.info("Task Name: ");
        String name = scanner.nextLine();

        LOGGER.info("Description: ");
        String desc = scanner.nextLine();

        LOGGER.info("Priority: ");
        String priority = scanner.nextLine();

        LOGGER.info("Status (e.g., Pending, Doing, Done): ");
        String status = scanner.nextLine();

        Task newTask = new Task();
        newTask.setName(name);
        newTask.setDescription(desc);
        newTask.setPriority(priority);
        newTask.setStatus(status);

        taskService.addTask(newTask);
        LOGGER.info("Task added successfully!");
    }

    private void listTasks() {
        LOGGER.info("\n--- TASK LIST ---");
        List<Task> tasks = taskService.getTasks();
        if (tasks.isEmpty()) {
            LOGGER.info("No tasks found.");
        } else {
            int count = 1;
            for (Task t : tasks) {
                String line = String.format("%d. Name: %s | ID: %d | Status: [%s]",
                        count, t.getName(), t.getId(), t.getStatus());
                LOGGER.info(line);
                count++;
            }
        }
    }

    private void statusTask() {
        int id = readInt("Enter Task ID: ");
        LOGGER.info("Enter New Status: ");
        String newStatus = scanner.nextLine();

        if (taskService.updateTaskStatus(id, newStatus)) {
            LOGGER.info("Status updated!");
        } else {
            LOGGER.warning("Task not found.");
        }
    }

    private void removeTask() {
        int id = readInt("Enter Task ID to remove: ");
        if (taskService.removeTask(id)) {
            LOGGER.info("Task removed.");
        } else {
            LOGGER.warning("Task not found.");
        }
    }

    private void searchTasks() {
        LOGGER.info("Search by name: ");
        String query = scanner.nextLine();

        List<Task> results = taskService.searchTasksByName(query);

        if (results.isEmpty()) {
            LOGGER.log(Level.WARNING, "No task found matching: {0} ", query);
        } else {
            LOGGER.info("\n--- SEARCH RESULTS ---");
            int count = 1;
            for (Task t : results) {
                LOGGER.log(Level.INFO, "{0}. {1} (ID: {2}) | Status: [{3}]",
                        new Object[]{count, t.getName(), t.getId(), t.getStatus()});
                count++;
            }
        }
    }

    private int readInt(String prompt) {
        while (true) {
            try {
                LOGGER.info(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException _) {
                LOGGER.warning("Invalid input. Please enter a number.");
            }
        }
    }
}