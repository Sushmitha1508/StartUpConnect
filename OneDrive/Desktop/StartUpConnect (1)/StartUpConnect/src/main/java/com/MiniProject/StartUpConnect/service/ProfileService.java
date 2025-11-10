package com.MiniProject.StartUpConnect.service;


import com.MiniProject.StartUpConnect.model.Startup;
import com.MiniProject.StartUpConnect.model.Investor;
import com.MiniProject.StartUpConnect.model.User;
import com.MiniProject.StartUpConnect.repository.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {
    private final UserRepository userRepo;
    private final StartupRepository startupRepo;
    private final InvestorRepository investorRepo;

    public ProfileService(UserRepository userRepo, StartupRepository startupRepo, InvestorRepository investorRepo) {
        this.userRepo = userRepo;
        this.startupRepo = startupRepo;
        this.investorRepo = investorRepo;
    }

    public User getCurrentUser() {
        String email = SecurityContextHolder.getContext()
                .getAuthentication().getName();
        return userRepo.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public void updateStartupProfile(Startup updated) {
        User user = getCurrentUser();
        if (!"STARTUP".equals(user.getRole())) throw new RuntimeException("Unauthorized");
        Startup existing = startupRepo.findByUserId(user.getId());
        if (existing == null) {
            updated.setUserId(user.getId());
            startupRepo.save(updated);
        } else {
            // Merge fields
            existing.setPitch(updated.getPitch());
            // ... other fields
            startupRepo.save(existing);
        }
    }

    // Similar for updateInvestorProfile
}
