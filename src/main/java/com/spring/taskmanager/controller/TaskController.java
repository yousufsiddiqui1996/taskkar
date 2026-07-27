package com.spring.taskmanager.controller;

import com.spring.taskmanager.DTO.TaskRequest;
import com.spring.taskmanager.DTO.TaskResponse;
import com.spring.taskmanager.service.TaskService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/task")
    public TaskResponse createTask(TaskRequest taskRequest){
        return taskService.createTask(taskRequest);
    }
}
