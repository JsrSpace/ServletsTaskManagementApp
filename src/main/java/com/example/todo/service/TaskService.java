package com.example.todo.service;

import com.example.todo.dao.TaskDao;
import com.example.todo.model.Task;


import java.util.List;
import java.util.Optional;

public class TaskService {
    private static final TaskService INSTANCE = new TaskService();
    private final TaskDao taskDao = TaskDao.getINSTANCE();

    public Optional<Task> getTaskById(Long id) {
        return taskDao.findById(id);
    }

    public List<Task> getTaskForUser(Long userId) {
        return taskDao.findAllByUserId(userId);
    }

    public void completeTask(Long taskId) {
        taskDao.markCompleted(taskId);
    }

    public boolean updateTask(Task task) {
        return taskDao.update(task);
    }

    public void deleteTaskById(Long id) {
        taskDao.findById(id).ifPresent(task -> taskDao.delete(task));
    }

    public Task createTask(String title, String description, Long userId) {
        Task task = new Task(null, title, description, false, userId);

        return taskDao.save(task);
    }

    public static TaskService getINSTANCE() {
        return INSTANCE;
    }

    private TaskService(){}
}
