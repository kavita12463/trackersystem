package com.productivitytracker.tracker;

import com.productivitytracker.tracker.util.IdleDetector;
import com.productivitytracker.tracker.util.WindowTracker;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class TrackerApplication {

	public static void main(String[] args) throws Exception {

		SpringApplication.run(TrackerApplication.class, args);

		// TEMP TEST LOOP

	}
}