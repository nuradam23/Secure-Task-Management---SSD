package com.example.securetask.repository;

import com.example.securetask.model.Task;
import com.example.securetask.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByOwner(User owner);           // normal user sees own tasks
    List<Task> findAll();                          // admin sees all
    // Spring Data generates safe parameterized SQL — never string concat
}

