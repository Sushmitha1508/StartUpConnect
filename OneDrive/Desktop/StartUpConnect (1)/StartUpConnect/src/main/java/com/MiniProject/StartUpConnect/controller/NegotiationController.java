package com.MiniProject.StartUpConnect.controller;

import com.MiniProject.StartUpConnect.model.Negotiation;
import com.MiniProject.StartUpConnect.repository.NegotiationRepository;
import com.MiniProject.StartUpConnect.service.FileService;
import com.MiniProject.StartUpConnect.service.NegotiationService;
import com.MiniProject.StartUpConnect.service.ProfileService;
import io.jsonwebtoken.io.IOException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;

@RestController
@RequestMapping("/api/negotiate/{matchId}")
@RequiredArgsConstructor  // This will generate the constructor
public class NegotiationController {

    private final NegotiationService negoService;
    private final FileService fileService;
    private final NegotiationRepository NegotiationRepository;  // Add this
    private final ProfileService ProfileService;


    @PostMapping("/message")
    public ResponseEntity<Void> sendMessage(@PathVariable String matchId, @RequestBody Negotiation.Message msg) {
        negoService.sendMessage(matchId, msg);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/offer")
    public ResponseEntity<Void> addOffer(@PathVariable String matchId, @RequestBody Negotiation.Offer offer) {
        // Similar to sendMessage, but add to offers
        return ResponseEntity.ok().build();
    }

    @PostMapping("/{negotiationId}/document")
    public ResponseEntity<String> uploadDocument(
            @PathVariable String negotiationId,
            @RequestParam("file") MultipartFile file) {

        try {
            // 1. Find negotiation
            Negotiation negotiation = NegotiationRepository.findById(negotiationId)
                    .orElseThrow(() -> new RuntimeException("Negotiation not found: " + negotiationId));

            // 2. Upload file
            String fileUrl = fileService.uploadFile(file);

            // 3. Create DocumentItem
            Negotiation.DocumentItem doc = new Negotiation.DocumentItem();
            doc.setName(file.getOriginalFilename());
            doc.setUrl(fileUrl);
            doc.setUploadedBy(ProfileService.getCurrentUser().getId());
            negotiation.getDocuments().add(doc);

            // 4. Save
            NegotiationRepository.save(negotiation);
            return ResponseEntity.ok(fileUrl);

        } catch (IOException e) {
            return ResponseEntity.status(500).body("File upload failed: " + e.getMessage());
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (java.io.IOException e) {
            throw new RuntimeException(e);
        }
    }

    @MessageMapping("/negotiate/{matchId}")
    @SendTo("/topic/negotiate/{matchId}")
    public Negotiation.Message handleMessage(@DestinationVariable String matchId, Negotiation.Message msg) {
        negoService.sendMessage(matchId, msg);
        return msg;
    }
}