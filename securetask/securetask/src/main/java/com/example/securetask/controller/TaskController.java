package com.example.securetask.controller;

import com.example.securetask.dto.TaskDto;
import com.example.securetask.model.*;
import com.example.securetask.service.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/tasks")
@RequiredArgsConstructor
public class TaskController {

    private final TaskService taskService;
    private final UserService userService;
    private final AuditService auditService;

    private User getCurrentUser(UserDetails ud) {
        return userService.findByUsername(ud.getUsername());
    }

    @GetMapping
    public String listTasks(@AuthenticationPrincipal UserDetails ud, Model model) {
        User user = getCurrentUser(ud);
        model.addAttribute("tasks", taskService.getTasksForUser(user));
        return "tasks/list";
    }

    @GetMapping("/new")
    public String newTaskForm(Model model) {
        model.addAttribute("taskDto", new TaskDto());
        model.addAttribute("statuses", Task.TaskStatus.values());
        return "tasks/form";
    }

    @PostMapping("/new")
    public String createTask(@Valid @ModelAttribute TaskDto dto,
                             BindingResult result,
                             @RequestParam(required = false) MultipartFile attachment,
                             @AuthenticationPrincipal UserDetails ud,
                             HttpServletRequest request, Model model) throws Exception {
        if (result.hasErrors()) {
            model.addAttribute("statuses", Task.TaskStatus.values());
            return "tasks/form";
        }
        User user = getCurrentUser(ud);
        taskService.createTask(dto, user, attachment);
        auditService.log("TASK_CREATE", ud.getUsername(), "Task: " + dto.getTitle(), request);
        return "redirect:/tasks";
    }

    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Long id,
                           @AuthenticationPrincipal UserDetails ud, Model model) {
        User user = getCurrentUser(ud);
        Task task = taskService.getTaskForUser(id, user); // IDOR check inside
        TaskDto dto = new TaskDto();
        dto.setTitle(task.getTitle()); dto.setDescription(task.getDescription());
        dto.setStatus(task.getStatus()); dto.setDueDate(task.getDueDate());
        model.addAttribute("taskDto", dto);
        model.addAttribute("taskId", id);
        model.addAttribute("statuses", Task.TaskStatus.values());
        return "tasks/form";
    }

    @PostMapping("/edit/{id}")
    public String updateTask(@PathVariable Long id,
                             @Valid @ModelAttribute TaskDto dto,
                             BindingResult result,
                             @AuthenticationPrincipal UserDetails ud,
                             HttpServletRequest request, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("statuses", Task.TaskStatus.values());
            model.addAttribute("taskId", id);
            return "tasks/form";
        }
        taskService.updateTask(id, dto, getCurrentUser(ud));
        auditService.log("TASK_UPDATE", ud.getUsername(), "Task ID: " + id, request);
        return "redirect:/tasks";
    }

    @PostMapping("/delete/{id}")
    public String deleteTask(@PathVariable Long id,
                             @AuthenticationPrincipal UserDetails ud,
                             HttpServletRequest request) {
        taskService.deleteTask(id, getCurrentUser(ud));
        auditService.log("TASK_DELETE", ud.getUsername(), "Task ID: " + id, request);
        return "redirect:/tasks";
    }
}
