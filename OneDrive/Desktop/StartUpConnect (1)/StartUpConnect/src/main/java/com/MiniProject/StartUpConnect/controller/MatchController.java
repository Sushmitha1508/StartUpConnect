package com.MiniProject.StartUpConnect.controller;

import com.MiniProject.StartUpConnect.model.Match;
import com.MiniProject.StartUpConnect.service.RecommendationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/matches")
public class MatchController {
    private final RecommendationService recService;

    public MatchController(RecommendationService recService) {
        this.recService = recService;
    }

    @GetMapping
    public ResponseEntity<List<Match>> getMatches() {
        return ResponseEntity.ok(recService.getRecommendationsForUser());
    }
}