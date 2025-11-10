package com.MiniProject.StartUpConnect.service;


import com.MiniProject.StartUpConnect.model.Negotiation;
import com.MiniProject.StartUpConnect.repository.NegotiationRepository;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Service;

@Service
public class NegotiationService {
    private final NegotiationRepository negoRepo;
    private final SimpMessagingTemplate messagingTemplate;  // For WebSocket

    public NegotiationService(NegotiationRepository negoRepo, SimpMessagingTemplate messagingTemplate) {
        this.negoRepo = negoRepo;
        this.messagingTemplate = messagingTemplate;
    }

    public void sendMessage(String matchId, Negotiation.Message msg) {
        Negotiation nego = negoRepo.findByMatchId(matchId);
        if (nego == null) {
            nego = new Negotiation();
            nego.setMatchId(matchId);
        }
        nego.getMessages().add(msg);
        negoRepo.save(nego);
        messagingTemplate.convertAndSend("/topic/negotiate/" + matchId, msg);
    }

    // Similar methods for addOffer, uploadDocument (use S3 for files)
}
