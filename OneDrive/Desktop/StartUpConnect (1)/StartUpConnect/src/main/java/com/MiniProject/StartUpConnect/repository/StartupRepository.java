package com.MiniProject.StartUpConnect.repository;

import com.MiniProject.StartUpConnect.model.Startup;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StartupRepository extends MongoRepository<Startup, String> {
    Startup findByUserId(String userId);
}