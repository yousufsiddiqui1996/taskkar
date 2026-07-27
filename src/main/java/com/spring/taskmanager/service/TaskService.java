package com.spring.taskmanager.service;

import com.spring.taskmanager.DTO.TaskRequest;
import com.spring.taskmanager.DTO.TaskResponse;
import com.spring.taskmanager.entity.Task;
import com.spring.taskmanager.mapper.TaskMapper;
import com.spring.taskmanager.repository.TaskRepository;
import org.springframework.stereotype.Service;

@Service
public class TaskService {
    private final TaskRepository taskRepository;
    private final TaskMapper taskMapper;
    public TaskService(TaskRepository taskRepository, TaskMapper taskMapper) {
        this.taskRepository = taskRepository;
        this.taskMapper = taskMapper;
    }

    public TaskResponse createTask(TaskRequest taskReqeust){
        Task task = taskMapper.toTaskEntity(taskReqeust);
        taskRepository.save(task);
        return taskMapper.toTaskResponse(taskRepository.save(task));
    }
}
