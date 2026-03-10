package service;

import model.Task;
import repository.TaskRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskService {
    private final List<Task> tasks;
    private final TaskRepository taskRepository;

    public TaskService(List<Task> tasks, TaskRepository taskRepository) {
        this.tasks = (tasks != null) ? tasks : new ArrayList<>();
        this.taskRepository = taskRepository;
    }

    private int generateNextId() {
        return tasks.stream()
                .mapToInt(Task::getId)
                .max()
                .orElse(0) + 1;
    }

    public Task getTaskById(int id) {
        return tasks.stream()
                .filter(task -> task.getId() == id)
                .findFirst()
                .orElse(null);
    }

    public void addTask(Task task) {
        if (task == null) return;

        if (task.getName() != null) {
            task.setName(task.getName().replace(";", ","));
        }
        if (task.getDescription() != null) {
            task.setDescription(task.getDescription().replace(";", ","));
        }

        task.setId(generateNextId());
        tasks.add(task);
    }

    public boolean removeTask(int id) {
        return tasks.removeIf(task -> task.getId() == id);
    }

    public boolean updateTaskStatus(int id, String status) {
        Task task = getTaskById(id);
        if (task != null) {
            task.setStatus(status);
            return true;
        }
        return false;
    }

    public List<Task> searchTasksByName(String query) {
        if (query == null || query.isBlank()) {
            return new ArrayList<>();
        }

        String lowerCaseQuery = query.toLowerCase();
        return tasks.stream()
                .filter(t -> t.getName() != null && t.getName().toLowerCase().contains(lowerCaseQuery))
                .collect(Collectors.toList());
    }

    public void saveTasks() {
        if (taskRepository != null) {
            taskRepository.save(this.tasks);
        }
    }

    public List<Task> getTasks() {
        return new ArrayList<>(tasks);
    }
}