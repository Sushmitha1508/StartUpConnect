package com.MiniProject.StartUpConnect.controller;



import com.MiniProject.StartUpConnect.model.Startup;
import com.MiniProject.StartUpConnect.model.Investor;
import com.MiniProject.StartUpConnect.service.ProfileService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/profile")
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @GetMapping
    public ResponseEntity<?> getProfile() {
        // Based on role, return Startup or Investor
        return ResponseEntity.ok(profileService.getCurrentUser());
    }

    @PutMapping("/startup")
    public ResponseEntity<Void> updateStartup(@RequestBody Startup updated) {
        profileService.updateStartupProfile(updated);
        return ResponseEntity.ok().build();
    }

    // Similar for /investor
}
