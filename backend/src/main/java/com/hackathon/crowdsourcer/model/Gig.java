package com.hackathon.crowdsourcer.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "gigs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Gig {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "artist_id", nullable = false)
    @JsonIgnore
    private Artist artist;
    
    @Column(nullable = false)
    private String title;
    
    @Column(length = 2000)
    private String description;
    
    @Column(nullable = false)
    private String city;
    
    @Column(nullable = false)
    private String region;
    
    @Column(nullable = false)
    private String venue;
    
    @Column(nullable = false)
    private LocalDate gigDate;
    
    @Column(nullable = false)
    private Double fundingGoal;
    
    @Column(nullable = false)
    private Double currentAmount = 0.0;
    
    @Column(nullable = false)
    private Integer minimumFans = 50; // Minimum pledges needed
    
    @Column(nullable = false)
    private Integer currentFanCount = 0;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private GigStatus status = GigStatus.PENDING;
    
    @Column(nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
    
    @OneToMany(mappedBy = "gig", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Pledge> pledges = new ArrayList<>();
    
    public enum GigStatus {
        PENDING,      // Awaiting funding
        CONFIRMED,    // Funding goal reached
        CANCELLED,    // Artist cancelled
        COMPLETED     // Gig happened
    }
    
    // Helper method to check if funding goal is met
    public boolean isFundingGoalMet() {
        return currentAmount >= fundingGoal && currentFanCount >= minimumFans;
    }
    
    // Calculate funding progress percentage
    public Double getFundingProgress() {
        return (currentAmount / fundingGoal) * 100;
    }
}
