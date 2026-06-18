package com.example.securetask.controller;

import com.example.securetask.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin")
@PreAuthorize("hasRole('ADMIN')")   // ALL admin endpoints require ADMIN role
@RequiredArgsConstructor
public class AdminController {

    private final AuditLogRepository auditLogRepository;
    private final TaskRepository taskRepository;
    private final UserRepository userRepository;

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("totalTasks", taskRepository.count());
        model.addAttribute("totalUsers", userRepository.count());
        return "admin/dashboard";
    }

    @GetMapping("/audit-log")
    public String auditLog(@RequestParam(defaultValue = "0") int page, Model model) {
        Pageable pageable = PageRequest.of(page, 20,
                Sort.by("timestamp").descending());
        var logs = auditLogRepository.findAllByOrderByTimestampDesc(pageable);
        model.addAttribute("logs", logs);
        model.addAttribute("page", page);  // ← add this line
        return "admin/audit-log";
    }

    @GetMapping("/tasks")
    public String allTasks(Model model) {
        model.addAttribute("tasks", taskRepository.findAll());
        return "admin/tasks";
    }
}
