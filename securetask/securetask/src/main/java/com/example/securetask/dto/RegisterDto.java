package com.example.securetask.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

    @Data
    public class RegisterDto {

        @NotBlank(message = "Username is required")
        @Size(min = 3, max = 50, message = "Username must be 3-50 characters")
        @Pattern(regexp = "^[a-zA-Z0-9_]+$", message = "Username: letters, numbers, underscore only")
        private String username;

        @NotBlank(message = "Email is required")
        @Email(message = "Invalid email format")
        private String email;

        // Min 8 chars, 1 uppercase, 1 digit, 1 special char
        @NotBlank(message = "Password is required")
        @Pattern(
                regexp = "^(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
                message = "Password: min 8 chars, 1 uppercase, 1 number, 1 special char"
        )
        private String password;
    }


