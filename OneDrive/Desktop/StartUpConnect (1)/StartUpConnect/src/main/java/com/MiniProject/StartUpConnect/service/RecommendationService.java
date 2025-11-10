package com.MiniProject.StartUpConnect.service;



import com.MiniProject.StartUpConnect.model.*;
import com.MiniProject.StartUpConnect.repository.*;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecommendationService {
    private final StartupRepository startupRepo;
    private final InvestorRepository investorRepo;
    private final MatchRepository matchRepo;
    private final UserRepository userRepo;          // <-- NEW
    private final ProfileService profileService;    // <-- will be injected

    public RecommendationService(
            StartupRepository startupRepo,
            InvestorRepository investorRepo,
            MatchRepository matchRepo,
            UserRepository userRepo,
            ProfileService profileService) {
        this.startupRepo = startupRepo;
        this.investorRepo = investorRepo;
        this.matchRepo = matchRepo;
        this.userRepo = userRepo;
        this.profileService = profileService;
    }

    private User getUserById(String id) {
        return userRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found: " + id));
    }

    @Scheduled(cron = "0 0 2 * * ?")  // Nightly at 2 AM
    public void recomputeMatches() {
        List<Startup> startups = startupRepo.findAll();
        List<Investor> investors = investorRepo.findAll();
        for (Startup s : startups) {
            User su = getUserById(s.getUserId());  // Assume helper method
            for (Investor i : investors) {
                User iu = getUserById(i.getUserId());
                double score = calculateScore(s, su, i, iu);

                Match match = matchRepo.findByStartupIdAndInvestorId(s.getId(), i.getId());
                if (match == null) {
                    match = new Match();
                    match.setStartupId(s.getId());
                    match.setInvestorId(i.getId());
                }

                match.setScore(score);
                match.setStatus("PENDING");
                matchRepo.save(match);
            }
        }
    }




    private double calculateScore(Startup s, User su, Investor i, User iu) {
        double score = 0;
        // Industry overlap
        long industryMatch = su.getPreferences().getIndustries().stream()
                .filter(iu.getPreferences().getIndustries()::contains).count();
        score += industryMatch * 0.2;
        // Stage match
        String startupStage = s.getFundingAsk().getStage();   // now exists
        if (iu.getPreferences().getStage().contains(startupStage)) {
            score += 0.3;
        }
        // Amount range
        double ask = s.getFundingAsk().getAmount();
        User.Preferences.AmountRange range = iu.getPreferences().getInvestmentRange();
        if (ask >= range.getMin() && ask <= range.getMax()) {
            score += 0.3;
        }
        // Geo
        if (iu.getPreferences().getGeography().contains(su.getProfile().getLocation())) {
            score += 0.2;
        }
        return Math.min(score, 1.0);
    }

    public List<Match> getRecommendationsForUser() {
        User current = profileService.getCurrentUser();   // <-- Fixed: added ()
        if ("STARTUP".equals(current.getRole())) {
            Startup s = startupRepo.findByUserId(current.getId());
            return matchRepo.findByStartupId(s.getId());
        } else {
            Investor inv = investorRepo.findByUserId(current.getId());
            return matchRepo.findByInvestorId(inv.getId());
        }
    }
}
