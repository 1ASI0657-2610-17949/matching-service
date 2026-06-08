package com.larana.matching_service.application.internal.eventhandlers;

import com.larana.matching_service.domain.model.aggregates.MatchingSession;
import com.larana.matching_service.domain.model.events.DonationCreatedEvent;
import com.larana.matching_service.infrastructure.persistence.jpa.repositories.MatchingSessionRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class DonationCreatedEventHandler {

    private final MatchingSessionRepository matchingSessionRepository;

    public DonationCreatedEventHandler(MatchingSessionRepository matchingSessionRepository) {
        this.matchingSessionRepository = matchingSessionRepository;
    }

    @KafkaListener(topics = "donations", groupId = "matching-service")
    public void handle(DonationCreatedEvent event) {
        System.out.println("Received DonationCreatedEvent for Donation ID: " + event.getDonationId());
        
        // Orchestrate matching logic
        MatchingSession session = new MatchingSession(event.getDonationId());
        
        // Dummy prioritization logic based on distance (would call an external API or DB query in reality)
        session.addNgoPriority(101L, 95.5); // NGO 101, High Priority
        session.addNgoPriority(102L, 80.0); // NGO 102, Medium Priority
        
        session.completeSession();
        matchingSessionRepository.save(session);
        System.out.println("Matching session completed and saved.");
    }
}
