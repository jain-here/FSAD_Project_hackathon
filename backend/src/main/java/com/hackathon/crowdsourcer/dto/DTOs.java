package com.hackathon.crowdsourcer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

// Artist DTOs
@Data
@NoArgsConstructor
@AllArgsConstructor
class CreateArtistRequest {
    private String name;
    private String email;
    private String genre;
    private String bio;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
class ArtistResponse {
    private Long id;
    private String name;
    private String email;
    private String genre;
    private String bio;
}

// Fan DTOs
@Data
@NoArgsConstructor
@AllArgsConstructor
class CreateFanRequest {
    private String name;
    private String email;
    private String city;
    private String region;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
class FanResponse {
    private Long id;
    private String name;
    private String email;
    private String city;
    private String region;
}

// Gig DTOs
@Data
@NoArgsConstructor
@AllArgsConstructor
class CreateGigRequest {
    private Long artistId;
    private String title;
    private String description;
    private String city;
    private String region;
    private String venue;
    private LocalDate gigDate;
    private Double fundingGoal;
    private Integer minimumFans;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
class GigResponse {
    private Long id;
    private Long artistId;
    private String artistName;
    private String title;
    private String description;
    private String city;
    private String region;
    private String venue;
    private LocalDate gigDate;
    private Double fundingGoal;
    private Double currentAmount;
    private Integer minimumFans;
    private Integer currentFanCount;
    private String status;
    private Double fundingProgress;
    private Boolean isFundingGoalMet;
}

// Pledge DTOs
@Data
@NoArgsConstructor
@AllArgsConstructor
class CreatePledgeRequest {
    private Long gigId;
    private Long fanId;
    private Double amount;
    private Integer ticketCount;
    private String message;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
class PledgeResponse {
    private Long id;
    private Long gigId;
    private String gigTitle;
    private Long fanId;
    private String fanName;
    private String fanCity;
    private Double amount;
    private Integer ticketCount;
    private String message;
    private String createdAt;
}

// Analytics DTOs
@Data
@NoArgsConstructor
@AllArgsConstructor
class RegionDensityResponse {
    private String city;
    private String region;
    private Long pledgeCount;
    private Double totalAmount;
}

@Data
@NoArgsConstructor
@AllArgsConstructor
class DashboardStatsResponse {
    private Long totalGigs;
    private Long confirmedGigs;
    private Long pendingGigs;
    private Long totalPledges;
    private Double totalFundingRaised;
    private Long totalFans;
    private Long totalArtists;
}
