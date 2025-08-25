package com.example.t1_final_project.scheduler;

import com.example.t1_final_project.service.LimitService;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class LimitScheduledManager {

    private final LimitService limitService;

    @Scheduled(cron = "${scheduled.reset-cron}")
    public void resetLimits() {
        System.out.println("Resetting daily limits");
        limitService.resetBalance();
    }
}
