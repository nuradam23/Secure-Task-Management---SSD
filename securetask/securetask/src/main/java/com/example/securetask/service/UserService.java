package com.example.securetask.service;

import com.example.securetask.dto.RegisterDto;
import com.example.securetask.model.Role;
import com.example.securetask.model.User;
import com.example.securetask.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service @RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // Called by Spring Security on every login attempt
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"));
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())     // already BCrypt hashed
                .roles(user.getRole().name().replace("ROLE_", ""))
                .build();
    }

    public void register(RegisterDto dto) {
        if (userRepository.existsByUsername(dto.getUsername()))
            throw new RuntimeException("Username already taken");
        if (userRepository.existsByEmail(dto.getEmail()))
            throw new RuntimeException("Email already registered");

        User user = User.builder()
                .username(dto.getUsername())
                .email(dto.getEmail())
                .password(passwordEncoder.encode(dto.getPassword()))  // BCrypt hash
                .role(Role.ROLE_USER)
                .build();
        userRepository.save(user);
    }

    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }
}


