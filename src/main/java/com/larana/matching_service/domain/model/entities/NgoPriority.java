package com.larana.matching_service.domain.model.entities;

import jakarta.persistence.*;

@Entity
public class NgoPriority {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long ngoId;

    private Double score;

    public NgoPriority() {}

    public NgoPriority(Long ngoId, Double score) {
        this.ngoId = ngoId;
        this.score = score;
    }

    // Getters
    public Long getId() { return id; }
    public Long getNgoId() { return ngoId; }
    public Double getScore() { return score; }
}
