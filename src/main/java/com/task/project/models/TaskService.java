package com.task.project.models;

import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@Service
public class TaskService {
    private final Map<Long, Task> tasks;

    public TaskService() {
        tasks = Map.of(
                1L, new Task(1L, TaskPriority.MEDIUM, LocalDate.now().plusDays(10), TaskStatus.CREATED, LocalDateTime.now(), 1L, 1L, "Create java"),
                2L, new Task(2L, TaskPriority.HIGH, LocalDate.now().plusDays(15), TaskStatus.IN_PROGRESS, LocalDateTime.now(), 2L, 2L, "Delete java")
                );
    }

    public Task findTaskById(Long id) {
        if (!tasks.containsKey(id)) {
            throw new NoSuchElementException("Reservation with id " + id + " does not exist");
        }

        return tasks.get(id);
    }

    public List<Task> findAllTask() {
        return tasks.values().stream().toList();
    }
}
