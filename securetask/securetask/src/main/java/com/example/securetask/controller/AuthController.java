package com.example.securetask.controller;

import com.example.securetask.dto.RegisterDto;
import com.example.securetask.service.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller @RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    private final AuditService auditService;

    @GetMapping("/login")
    public String loginPage() { return "auth/login"; }

    @GetMapping("/register")
    public String registerPage(Model model) {
        model.addAttribute("registerDto", new RegisterDto());
        return "auth/register";
    }

    @PostMapping("/register")
    public String doRegister(@Valid @ModelAttribute RegisterDto dto,
                             BindingResult result, Model model,
                             HttpServletRequest request) {
        if (result.hasErrors()) return "auth/register";
        try {
            userService.register(dto);
            auditService.log("REGISTER", dto.getUsername(), "New user registered", request);
            return "redirect:/login?registered";
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
            return "auth/register";
        }
    }
}


