package com.example.securetask.dto;

import com.example.securetask.model.Task.TaskStatus;
import jakarta.validation.constraints.*;
import lombok.Data;
import java.time.LocalDate;

@Data
public class TaskDto {

    @NotBlank(message = "Title is required")
    @Size(max = 100, message = "Title must be under 100 characters")
    private String title;

    @Size(max = 500, message = "Description max 500 characters")
    private String description;

    @NotNull(message = "Status is required")
    private TaskStatus status;

    @Future(message = "Due date must be in the future")
    private LocalDate dueDate;
}

