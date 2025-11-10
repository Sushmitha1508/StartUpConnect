package com.MiniProject.StartUpConnect.repository;

import com.MiniProject.StartUpConnect.model.Investor;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface InvestorRepository extends MongoRepository<Investor, String> {
    Investor findByUserId(String userId);
}
