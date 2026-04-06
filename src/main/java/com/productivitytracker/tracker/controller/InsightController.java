package com.productivitytracker.tracker.controller;

import com.productivitytracker.tracker.model.InsightResponse;
import com.productivitytracker.tracker.service.InsightService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/insights")
@CrossOrigin
public class InsightController {

    @Autowired
    private InsightService service;

    @GetMapping
    public InsightResponse getInsights() {
        return service.calculateInsights();
    }
}
