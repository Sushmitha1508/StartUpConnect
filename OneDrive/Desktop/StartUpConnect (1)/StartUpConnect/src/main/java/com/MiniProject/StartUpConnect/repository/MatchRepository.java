package com.MiniProject.StartUpConnect.repository;

import com.MiniProject.StartUpConnect.model.Match;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface MatchRepository extends MongoRepository<Match, String> {
    List<Match> findByStartupId(String startupId);
    List<Match> findByInvestorId(String investorId);
    Match findByStartupIdAndInvestorId(String startupId, String investorId);
}
