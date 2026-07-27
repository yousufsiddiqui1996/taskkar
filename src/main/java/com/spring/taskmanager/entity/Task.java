package com.spring.taskmanager.entity;

import com.spring.taskmanager.entity.enums.Priority;
import com.spring.taskmanager.entity.enums.TaskStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.LocalDateTime;

@Entity
@Table(name = "tasks")
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name= "title")
    private String title;
    @Column(name= "description")
    private String description;
    @Column(name= "status")
    private TaskStatus status;
    @Column(name= "priority")
    private Priority priority;
    @CreatedDate
    @Column(name= "created_at")
    private LocalDateTime createAt;
    @LastModifiedDate
    @Column(name= "updated_at")
    private LocalDateTime updatedAt;

}
