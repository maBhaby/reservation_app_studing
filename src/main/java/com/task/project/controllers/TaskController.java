package com.task.project.controllers;

import com.task.project.models.Task;
import com.task.project.models.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class TaskController {

    @Autowired
    private TaskService taskService;

    @GetMapping(path = "task")
    public List<Task> getTasks() {
        return taskService.findAllTask();
    }

    @GetMapping(path = "task/{id}")
    public Task getTasks(@PathVariable Long id) {
        return taskService.findTaskById(id);
    }

//    @PostMapping(path = "task")
//    public Task createTask(@RequestBody Task task) {
//
//    }
}
 