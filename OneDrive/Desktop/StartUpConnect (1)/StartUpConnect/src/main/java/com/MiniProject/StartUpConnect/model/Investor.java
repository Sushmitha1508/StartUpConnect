package com.MiniProject.StartUpConnect.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "investors")
public class Investor {
    @Id
    private String id;
    private String userId;
    private Firm firm;
    private String investmentThesis;
    private List<String> portfolio;  // startup IDs
    private List<PastDeal> pastDeals;

    @Data
    public static class Firm {
        private String name;
        private String logo;
        private String website;
    }

    @Data
    public static class PastDeal {
        private String startup;
        private double amount;
        private Date date;
    }
}
