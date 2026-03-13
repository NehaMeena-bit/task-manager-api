package com.nehaDeveloper.TaskManager.scheduler;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class PendingTaskScheduler {

    @Scheduled(cron = "0 0 9 * * ?")
    public void checkPendingTasks() {

        System.out.println("Checking pending tasks every day at 9 AM");
    }
}