package com.hackathon.crowdsourcer.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GigDTO {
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
}
