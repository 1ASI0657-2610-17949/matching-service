package com.larana.matching_service.infrastructure.persistence.jpa.repositories;

import com.larana.matching_service.domain.model.aggregates.MatchingSession;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface MatchingSessionRepository extends JpaRepository<MatchingSession, Long> {
    Optional<MatchingSession> findByDonationId(Long donationId);
}
