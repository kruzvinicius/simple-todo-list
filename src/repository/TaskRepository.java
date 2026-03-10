package repository;

import model.Task;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class TaskRepository {
    private static final String FILE_NAME = "tasks.txt";
    private static final Logger LOGGER = Logger.getLogger(TaskRepository.class.getName());

    public void save(List<Task> tasks) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Task task : tasks) {
                String line = String.format("%d;%s;%s;%s;%s",
                        task.getId(),
                        task.getName(),
                        task.getDescription(),
                        task.getStatus(),
                        task.getPriority());

                writer.write(line);
                writer.newLine();
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "Error writing to file", e);
        }
    }

    public List<Task> load() {
        List<Task> tasks = new ArrayList<>();
        File file = new File(FILE_NAME);

        if (!file.exists()) return tasks;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                Task task = parseTask(line);
                if (task != null) {
                    tasks.add(task);
                }
            }
        } catch (IOException e) {
            LOGGER.log(Level.SEVERE, "CRITICAL: Error reading file", e);
        }
        return tasks;
    }
    private Task parseTask(String line) {
        if (line == null || line.isBlank()) {
            LOGGER.log(Level.WARNING, "Skipping malformed line: {0}", line);
            return null;
        }

        String[] parts = line.split(";");

        if (parts.length < 5) {
            LOGGER.log(Level.WARNING, "Skipping malformed line: {0}", line);
            return null;
        }

        try {
            int id = Integer.parseInt(parts[0]);
            return new Task(id, parts[1], parts[2], parts[3], parts[4]);
        } catch (NumberFormatException _) {
            LOGGER.log(Level.WARNING, "Invalid ID format on line: {0}", line);
            return null;
        }
    }
}