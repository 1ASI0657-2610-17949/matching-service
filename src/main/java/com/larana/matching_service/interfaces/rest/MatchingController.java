package com.larana.matching_service.interfaces.rest;

import com.larana.matching_service.domain.model.aggregates.MatchingSession;
import com.larana.matching_service.infrastructure.persistence.jpa.repositories.MatchingSessionRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/matching")
public class MatchingController {

    private final MatchingSessionRepository matchingSessionRepository;

    public MatchingController(MatchingSessionRepository matchingSessionRepository) {
        this.matchingSessionRepository = matchingSessionRepository;
    }

    @GetMapping("/donations/{donationId}")
    public ResponseEntity<MatchingSession> getMatchingSessionByDonationId(@PathVariable Long donationId) {
        return matchingSessionRepository.findByDonationId(donationId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }
}
