package com.MiniProject.StartUpConnect.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Data
@Document(collection = "matches")
public class Match {
    @Id
    private String id;
    private String startupId;
    private String investorId;
    private double score;
    private String status;  // PENDING, CONTACTED, etc.
    private Date lastActivity = new Date();
}
