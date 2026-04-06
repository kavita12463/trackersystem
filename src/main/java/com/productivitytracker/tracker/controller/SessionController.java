package com.productivitytracker.tracker.controller;



import com.productivitytracker.tracker.model.Session;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class SessionController {

    private List<Session> sessions = new ArrayList<>();

    // 🔥 Add session (call this manually for now)
    public void addSession(Session session) {
        sessions.add(session);
    }

    // 🔥 Get all sessions
    @GetMapping("/sessions")
    public List<Session> getSessions() {
        return sessions;
    }

    // 🔥 Analytics
    @GetMapping("/analytics")
    public Map<String, Object> getAnalytics() {

        int productive = 0;
        int distraction = 0;
        int total = 0;

        for (Session s : sessions) {
            total += s.getDuration();

            if ("productive".equals(s.getFinalCategory()))
                productive += s.getDuration();

            if ("distraction".equals(s.getFinalCategory()))
                distraction += s.getDuration();
        }

        double focusScore = total == 0 ? 0 : (double) productive / total * 100;

        Map<String, Object> map = new HashMap<>();
        map.put("productiveTime", productive);
        map.put("distractionTime", distraction);
        map.put("focusScore", focusScore);

        return map;
    }
}