package com.productivitytracker.tracker.model;


import lombok.Data;

@Data
public class Session {

    private String title;

    private long startTime;
    private long endTime;

    private int duration; // seconds

    private int switchCount;

    private long idleTime;

    private String aiCategory;

    private int score;

    private String finalCategory;

    public void setFocusScore(double focusScore) {
    }
}