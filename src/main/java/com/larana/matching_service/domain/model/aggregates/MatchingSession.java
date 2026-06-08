package com.larana.matching_service.domain.model.aggregates;

import com.larana.matching_service.domain.model.entities.NgoPriority;
import com.larana.matching_service.domain.model.valueobjects.MatchingStatus;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class MatchingSession {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long donationId;

    @Enumerated(EnumType.STRING)
    private MatchingStatus status;

    @OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "matching_session_id")
    private List<NgoPriority> prioritizedNgos;

    public MatchingSession() {
        this.prioritizedNgos = new ArrayList<>();
    }

    public MatchingSession(Long donationId) {
        this();
        this.donationId = donationId;
        this.status = MatchingStatus.IN_PROGRESS;
    }

    public void addNgoPriority(Long ngoId, Double score) {
        this.prioritizedNgos.add(new NgoPriority(ngoId, score));
    }

    public void completeSession() {
        this.status = MatchingStatus.COMPLETED;
    }

    // Getters
    public Long getId() { return id; }
    public Long getDonationId() { return donationId; }
    public MatchingStatus getStatus() { return status; }
    public List<NgoPriority> getPrioritizedNgos() { return prioritizedNgos; }
}
