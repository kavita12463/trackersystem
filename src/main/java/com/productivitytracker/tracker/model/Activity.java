
package com.productivitytracker.tracker.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "activity")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Activity {

    @Id
    private String id;

    private long timestamp;

    private String app;

    private String title;

    private String website;

    private boolean isIdle;

    private String category;
}