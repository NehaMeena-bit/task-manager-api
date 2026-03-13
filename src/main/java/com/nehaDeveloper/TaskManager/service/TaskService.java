package com.nehaDeveloper.TaskManager.service;

import com.nehaDeveloper.TaskManager.dto.TaskDTO;
import com.nehaDeveloper.TaskManager.entity.Task;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface TaskService {

    Task createTask(TaskDTO dto);

    Task getTask(Integer id);

    Task updateTask(Integer id, TaskDTO dto);

    void deleteTask(Integer id);

    List<Task> getAllTasks();

    List<Task> searchTasks(String keyword, String tag, LocalDate before, LocalDate after);

    Map<String,Object> getSummary();

    List<Task> getRecommendedTasks();

    List<Task> getTasksPaginated(int page,int size);
}