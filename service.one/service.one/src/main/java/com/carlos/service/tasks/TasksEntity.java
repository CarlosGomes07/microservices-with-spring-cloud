package com.carlos.service.tasks;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity(name= "Task")
@Table(name = "task")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TasksEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String email;

    private String title;
    private LocalDateTime dueDate;
    private boolean notified;

    public TasksEntity(TasksRequest taskRequest) {
        this.email = taskRequest.email();
        this.title = taskRequest.title();
        this.dueDate = taskRequest.dueDate();
        this.notified = taskRequest.notified();
    }

}
