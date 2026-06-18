package com.example.securetask.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity @Table(name = "audit_logs")
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class AuditLog {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String eventType;   // LOGIN_SUCCESS, LOGIN_FAILURE, TASK_CREATE, etc.
    private String username;
    private String ipAddress;
    private String details;
    private LocalDateTime timestamp = LocalDateTime.now();
}
