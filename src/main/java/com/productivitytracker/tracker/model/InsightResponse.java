package com.productivitytracker.tracker.model;

import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class InsightResponse {

    private long productiveTime;
    private long distractionTime;
    private long idleTime;
    private double focusScore;
    private long longestSession;
}
