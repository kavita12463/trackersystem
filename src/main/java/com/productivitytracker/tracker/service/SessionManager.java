package com.productivitytracker.tracker.service;

import com.productivitytracker.tracker.model.Session;
import com.productivitytracker.tracker.controller.SessionController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SessionManager {

    private Session currentSession = null;
    private String lastTitle = "";
    private int switchCount = 0;

    @Autowired
    private AIService aiService;

    @Autowired
    private SessionController sessionController;

    public Session process(String title, boolean isIdle) {

        long now = System.currentTimeMillis();

        // 🔥 FIRST SESSION
        if (currentSession == null) {
            currentSession = new Session();
            currentSession.setTitle(title);
            currentSession.setStartTime(now);

            lastTitle = title;
            switchCount = 0;

            return null;
        }

        // 🔥 NEW SESSION (TITLE CHANGE)
        if (!title.equals(lastTitle)) {

            switchCount++;

            currentSession.setEndTime(now);

            int duration = (int) ((now - currentSession.getStartTime()) / 1000);
            currentSession.setDuration(duration);
            currentSession.setSwitchCount(switchCount);

            // 🔥 AI CLASSIFICATION
            String aiCategory = aiService.classify(currentSession.getTitle());
            currentSession.setAiCategory(aiCategory);

            // 🔥 EVALUATE SESSION
            evaluateSession(currentSession);

            Session finishedSession = currentSession;

            // ✅ STORE SESSION FOR FRONTEND
            sessionController.addSession(finishedSession);

            // 🔥 START NEW SESSION
            currentSession = new Session();
            currentSession.setTitle(title);
            currentSession.setStartTime(now);

            lastTitle = title;
            switchCount = 0;

            return finishedSession;
        }

        // 🔥 SAME SESSION → UPDATE
        int duration = (int) ((now - currentSession.getStartTime()) / 1000);
        currentSession.setDuration(duration);

        if (isIdle) {
            currentSession.setIdleTime(currentSession.getIdleTime() + 5);
        }

        return null;
    }

    // =====================================================
    // 🔥 SCORING ENGINE (BEHAVIOR + AI)
    // =====================================================
    private void evaluateSession(Session session) {

        int score = 0;

        int duration = session.getDuration();
        long idle = session.getIdleTime();
        int switches = session.getSwitchCount();

        double idleRatio = (duration > 0) ? (double) idle / duration : 0;

        // 🔥 Duration scoring
        if (duration > 1200) score += 5;
        else if (duration > 600) score += 4;
        else if (duration > 300) score += 2;
        else if (duration < 30) score -= 2;

        // 🔥 Idle scoring
        if (idleRatio > 0.5) score -= 5;
        else if (idleRatio > 0.2) score -= 2;
        else score += 1;

        // 🔥 Switching behavior
        if (switches > 5) score -= 4;
        else if (switches > 2) score -= 2;
        else score += 1;

        // 🔥 AI influence
        String ai = session.getAiCategory();

        if ("productive".equals(ai)) score += 3;
        if ("distraction".equals(ai)) score -= 3;

        // 🔥 FINAL CATEGORY
        String category;

        if (score >= 5) category = "productive";
        else if (score <= -2) category = "distraction";
        else category = "neutral";

        session.setScore(score);
        session.setFinalCategory(category);

        // 🔥 OPTIONAL: Focus Score
        double focusScore = (1 - idleRatio) * (1.0 / (1 + switches));
        session.setFocusScore(focusScore);
    }
}