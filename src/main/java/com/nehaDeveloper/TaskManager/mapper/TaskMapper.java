package com.nehaDeveloper.TaskManager.mapper;

import com.nehaDeveloper.TaskManager.dto.TaskDTO;
import com.nehaDeveloper.TaskManager.entity.Task;
import com.nehaDeveloper.TaskManager.enums.Priority;
import com.nehaDeveloper.TaskManager.enums.Status;

import java.time.LocalDateTime;

public class TaskMapper {

    public static Task toEntity(TaskDTO dto) {

        Task task = new Task();

        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setPriority(Priority.valueOf(String.valueOf(dto.getPriority())));
        task.setStatus(Status.valueOf(String.valueOf(dto.getStatus())));
        task.setTags(dto.getTags());
        task.setDueDate(dto.getDueDate());
        task.setCreatedAt(LocalDateTime.now());
        task.setUpdatedAt(LocalDateTime.now());

        return task;
    }
}