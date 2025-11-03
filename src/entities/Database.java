package entities;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Database {
    private static final Map<String, User> usersByUsername = new HashMap<>();
    private static final Map<Integer, Task> tasksById = new HashMap<>();

    private static int nextUserId = 1;
    private static int nextTaskId = 1;


    public static User getUserByUsername(String username) {
        return usersByUsername.get(username);
    }

    public static User addUser(String username, String password) {
        if (usersByUsername.containsKey(username)) {
            return null; // Usuário já existe
        }
        User newUser = new User(nextUserId++, username, password);
        usersByUsername.put(username, newUser);
        return newUser;
    }


    public static Task addTask(String description, int userId) {
        Task newTask = new Task(nextTaskId++, description, userId);
        tasksById.put(newTask.getId(), newTask);
        return newTask;
    }

    public static List<Task> getTasksByUserId(int userId) {
        return tasksById.values().stream()
                .filter(task -> task.getUserId() == userId)
                .collect(Collectors.toList());
    }

    public static Task getTaskById(int taskId) {
        return tasksById.get(taskId);
    }

    public static boolean deleteTask(int taskId, int userId) {
        Task task = tasksById.get(taskId); 
        if (task != null && task.getUserId() == userId) {
            tasksById.remove(taskId);
            return true;
        }
        return false;
    }
}