package com.example.securetask.controller;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.servlet.resource.NoResourceFoundException;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AccessDeniedException.class)
    public String handleAccessDenied() {
        return "error/403";
    }

    @ExceptionHandler(NoResourceFoundException.class)
    public String handleNoResource() {
        return "error/404";
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneric(Exception e) {
        e.printStackTrace();
        return "error/500";
    }
}