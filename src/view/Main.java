package view;

import model.Task;
import repository.TaskRepository;
import service.TaskService;

import java.util.List;
import java.util.Scanner;
import java.util.logging.Logger;

public class Main {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    public static void main(String[] args) {
        TaskRepository repository = new TaskRepository();

        List<Task> loadedTasks = repository.load();

        TaskService service = new TaskService(loadedTasks, repository);

        try (Scanner scanner = new Scanner(System.in)) {
            Menu menu = new Menu(service, scanner);

            menu.start();

            service.saveTasks();
            LOGGER.info("System closed safely.");

        } catch (Exception e) {
            LOGGER.severe("Error occurred: " + e.getMessage());
        }
    }
}