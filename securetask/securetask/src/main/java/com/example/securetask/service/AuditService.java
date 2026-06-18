package com.example.securetask.service;

import com.example.securetask.model.AuditLog;
import com.example.securetask.repository.AuditLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import jakarta.servlet.http.HttpServletRequest;

@Service @RequiredArgsConstructor
public class AuditService {
    private final AuditLogRepository auditLogRepository;

    public void log(String eventType, String username, String details,
                    HttpServletRequest request) {
        String ip = request.getRemoteAddr();
        // NEVER log passwords or tokens
        AuditLog entry = AuditLog.builder()
                .eventType(eventType)
                .username(username)
                .ipAddress(ip)
                .details(details)
                .build();
        auditLogRepository.save(entry);
    }

}