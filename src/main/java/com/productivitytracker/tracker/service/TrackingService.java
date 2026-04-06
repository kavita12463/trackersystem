package com.productivitytracker.tracker.service;

import com.productivitytracker.tracker.model.Activity;
import com.productivitytracker.tracker.model.Session;
import com.productivitytracker.tracker.repository.ActivityRepository;
import com.productivitytracker.tracker.util.IdleDetector;
import com.productivitytracker.tracker.util.WindowTracker;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TrackingService {

    @Autowired
    private ActivityRepository activityRepository;

    @Autowired
    private SessionManager sessionManager;

    private String lastTitle = ""; // ✅ FIX: moved outside

    public void captureActivity() {

        String title = WindowTracker.getActiveWindowTitle();
        boolean isIdle = IdleDetector.isIdle(60000);

        if (title == null || title.trim().isEmpty()) return;

        // 🔥 Skip duplicate window
        if (title.equals(lastTitle)) {
            // BUT still process for session updates
            sessionManager.process(title, isIdle);
            return;
        }

        lastTitle = title;

        // 🔥 Process session
        Session session = sessionManager.process(title, isIdle);

        if (session != null) {
            System.out.println("Session Completed: " + session);
        }

        // 🔥 Save activity (raw log)
        Activity activity = new Activity();
        activity.setTimestamp(System.currentTimeMillis());
        activity.setTitle(title);
        activity.setApp(extractApp(title));
        activity.setWebsite(extractWebsite(title));
        activity.setIdle(isIdle);
        activity.setCategory(classify(title, isIdle));

        activityRepository.save(activity);

        System.out.println("Saved: " + title + " | Idle: " + isIdle);
    }

    // -------------------------------
    // Helper Methods
    // -------------------------------

    private String extractApp(String title) {
        title = title.toLowerCase();

        if (title.contains("chrome")) return "Chrome";
        if (title.contains("code")) return "VS Code";

        return "Other";
    }

    private String extractWebsite(String title) {
        title = title.toLowerCase();

        if (title.contains("youtube")) return "youtube";
        if (title.contains("leetcode")) return "leetcode";

        return "unknown";
    }

    private String classify(String title, boolean isIdle) {

        if (isIdle) return "idle";

        title = title.toLowerCase();

        if (title.contains("code") || title.contains("leetcode"))
            return "productive";

        if (title.contains("youtube"))
            return "distraction";

        return "neutral";
    }
}