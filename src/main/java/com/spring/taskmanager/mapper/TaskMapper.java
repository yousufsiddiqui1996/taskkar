package com.spring.taskmanager.mapper;

import com.spring.taskmanager.DTO.TaskRequest;
import com.spring.taskmanager.DTO.TaskResponse;
import com.spring.taskmanager.entity.Task;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface TaskMapper {
    Task toTaskEntity(TaskRequest taskRequest);

    TaskResponse toTaskResponse(Task task);
}
