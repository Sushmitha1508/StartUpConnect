package com.MiniProject.StartUpConnect.repository;

import com.MiniProject.StartUpConnect.model.Negotiation;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface NegotiationRepository extends MongoRepository<Negotiation, String> {
    Negotiation findByMatchId(String matchId);
}
