package com.nehaDeveloper.TaskManager.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskDTO {

    @NotBlank(message = "Title cannot be empty")
    private String title;

    private String description;

    private String priority;

    private String status;

    private String tags;

    private LocalDate dueDate;
}