package com.example.securetask.service;

import com.example.securetask.dto.TaskDto;
import com.example.securetask.model.*;
import com.example.securetask.repository.TaskRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.*;
import java.nio.file.*;
import java.util.*;

@Service @RequiredArgsConstructor
public class TaskService {
    private final TaskRepository taskRepository;
    private final String uploadDir = "./uploads";

    // Allowed file types (MIME whitelist)
    private static final Set<String> ALLOWED_TYPES =
            Set.of("image/jpeg","image/png","application/pdf");

    public List<Task> getTasksForUser(User user) {
        return taskRepository.findByOwner(user);
    }

    public Task createTask(TaskDto dto, User owner, MultipartFile file)
            throws IOException {
        Task task = Task.builder()
                .title(dto.getTitle())
                .description(dto.getDescription())
                .status(dto.getStatus())
                .dueDate(dto.getDueDate())
                .owner(owner)
                .build();

        if (file != null && !file.isEmpty()) {
            task.setAttachmentPath(saveFile(file));
        }
        return taskRepository.save(task);
    }

    public Task getTaskForUser(Long id, User owner) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Task not found"));
        // IDOR prevention — verify ownership
        if (!task.getOwner().getUsername().equals(owner.getUsername()))
            throw new org.springframework.security.access.AccessDeniedException("Not your task");
        return task;
    }

    public void updateTask(Long id, TaskDto dto, User owner) {
        Task task = getTaskForUser(id, owner);
        task.setTitle(dto.getTitle());
        task.setDescription(dto.getDescription());
        task.setStatus(dto.getStatus());
        task.setDueDate(dto.getDueDate());
        taskRepository.save(task);
    }

    public void deleteTask(Long id, User owner) {
        Task task = getTaskForUser(id, owner);
        taskRepository.delete(task);
    }

    // File upload security
    private String saveFile(MultipartFile file) throws IOException {
        // 1. Validate MIME type
        if (!ALLOWED_TYPES.contains(file.getContentType()))
            throw new RuntimeException("File type not allowed");

        // 2. Validate extension
        String original = file.getOriginalFilename();
        String ext = original.substring(original.lastIndexOf('.') + 1).toLowerCase();
        if (!Set.of("jpg","jpeg","png","pdf").contains(ext))
            throw new RuntimeException("Extension not allowed");

        // 3. Rename to UUID (prevent path traversal)
        String filename = UUID.randomUUID() + "." + ext;

        // 4. Save outside web root
        Path uploadPath = Paths.get(uploadDir);
        Files.createDirectories(uploadPath);
        Files.copy(file.getInputStream(), uploadPath.resolve(filename));
        return filename;
    }

}
