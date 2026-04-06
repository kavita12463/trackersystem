package com.productivitytracker.tracker.scheduler;



import com.productivitytracker.tracker.service.TrackingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class ActivityScheduler {

    @Autowired
    private TrackingService trackingService;

    @Scheduled(fixedRate = 5000)
    public void track() {
        trackingService.captureActivity();
    }
}
