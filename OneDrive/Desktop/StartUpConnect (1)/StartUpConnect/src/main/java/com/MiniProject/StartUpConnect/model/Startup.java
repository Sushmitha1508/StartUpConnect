package com.MiniProject.StartUpConnect.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;

@Data
@Document(collection = "startups")
public class Startup {
    @Id
    private String id;
    private String userId;
    private Pitch pitch;
    private Metrics metrics;
    private FundingAsk fundingAsk;
    private List<String> tags;
    private List<TeamMember> team;

    @Data
    public static class Pitch {
        private String title;
        private String oneLiner;
        private String deckUrl;
        private String videoUrl;
    }

    @Data
    public static class Metrics {
        private String traction;
        private double revenue;
        private int users;
        private double arr;
    }



    @Data
    public static class TeamMember {
        private String name;
        private String role;
        private String linkedin;
    }

    @Data
    public static class FundingAsk {
        private double amount;
        private double equity;
        private double valuation;
        private String stage;   // <-- NEW FIELD (PRE_SEED, SEED, SERIES_A …)
    }
}
