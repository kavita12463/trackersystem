package com.productivitytracker.tracker.repository;


import com.productivitytracker.tracker.model.Activity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ActivityRepository extends MongoRepository<Activity, String> {
}