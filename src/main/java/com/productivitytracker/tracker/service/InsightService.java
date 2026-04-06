package com.productivitytracker.tracker.service;

import com.productivitytracker.tracker.model.Activity;
import com.productivitytracker.tracker.model.InsightResponse;
import com.productivitytracker.tracker.repository.ActivityRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InsightService {

    @Autowired
    private ActivityRepository repository;

    public InsightResponse calculateInsights() {

        List<Activity> activities = repository.findAll();

        long productive = 0;
        long distraction = 0;
        long idle = 0;

        long session = 0;
        long maxSession = 0;

        for (int i = 0; i < activities.size(); i++) {

            Activity a = activities.get(i);

            if (a.isIdle()) {
                idle += 5;
                session = 0;
                continue;
            }

            if ("productive".equals(a.getCategory())) {
                productive += 5;
                session += 5;
            } else if ("distraction".equals(a.getCategory())) {
                distraction += 5;
                session = 0;
            }

            maxSession = Math.max(maxSession, session);
        }

        double focusScore = (productive + distraction) == 0 ? 0 :
                (double) productive / (productive + distraction);

        return new InsightResponse(
                productive,
                distraction,
                idle,
                focusScore,
                maxSession
        );
    }
}