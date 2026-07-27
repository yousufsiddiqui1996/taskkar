package com.spring.taskmanager.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class TaskRequest {
    @NotBlank(message = "title cannot be null")
    private String title;

    private String description;

    @NotBlank(message = "title cannot be null")
    private String priority;
}
