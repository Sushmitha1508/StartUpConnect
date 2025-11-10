package com.MiniProject.StartUpConnect.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Data
@Document(collection = "negotiations")
public class Negotiation {
    @Id
    private String id;
    private String matchId;
    private List<Message> messages;
    private List<Offer> offers;
    private List<DocumentItem> documents = new ArrayList<>();;



    @Data
    public static class Message {
        private String senderId;
        private String text;
        private Date timestamp = new Date();
        private String type;  // TEXT, OFFER, COUNTER
    }

    @Data
    public static class Offer {
        private String from;  // STARTUP or INVESTOR
        private double amount;
        private double equity;
        private double valuation;
        private String terms;
        private String status;  // PENDING, ACCEPTED, REJECTED
        private Date timestamp = new Date();
    }

    @Data
    public static class DocumentItem {
        private String name;
        private String url;
        private String uploadedBy;
    }
}
