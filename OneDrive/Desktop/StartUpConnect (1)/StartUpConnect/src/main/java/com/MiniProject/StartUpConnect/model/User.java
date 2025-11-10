package com.MiniProject.StartUpConnect.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;
import java.util.List;

@Data
@Document(collection = "users")
public class User {
    @Id
    private String id;
    private String email;
    private String passwordHash;
    private String role;  // "STARTUP" or "INVESTOR"
    private Profile profile;
    private Preferences preferences;
    private Date createdAt = new Date();
    private boolean verified = false;
//    add a phone number, age
    @Data
    public static class Profile {
        private String name;
        private String avatar;
        private String bio;
        private String location;
        private String website;
    }

    @Data
    public static class Preferences {
        private List<String> industries;
        private List<String> stage;
        private AmountRange investmentRange;
        private List<String> geography;

        @Data
        public static class AmountRange {
            private double min;
            private double max;
        }
    }
}
