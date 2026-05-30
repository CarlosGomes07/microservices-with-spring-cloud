package com.carlos.service.tasks;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class TasksNotificationSchedule {
    
    private final TaskService taskService;

    public TasksNotificationSchedule(TaskService taskService) {
        this.taskService = taskService;
    }


    @Scheduled(fixedRate = 60)
    public void checkTasks() {
        this.taskService.sendNotificationForDueTasks();
    }
}
