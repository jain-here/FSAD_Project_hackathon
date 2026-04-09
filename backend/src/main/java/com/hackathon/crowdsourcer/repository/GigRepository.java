package com.hackathon.crowdsourcer.repository;

import com.hackathon.crowdsourcer.model.Gig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface GigRepository extends JpaRepository<Gig, Long> {
    
    List<Gig> findByArtistId(Long artistId);
    
    List<Gig> findByStatus(Gig.GigStatus status);
    
    List<Gig> findByCity(String city);
    
    List<Gig> findByRegion(String region);
    
    // Find gigs ordered by funding progress
    @Query("SELECT g FROM Gig g WHERE g.status = 'PENDING' ORDER BY (g.currentAmount / g.fundingGoal) DESC")
    List<Gig> findPendingGigsOrderedByProgress();
    
    // Find gigs close to funding goal
    @Query("SELECT g FROM Gig g WHERE g.status = 'PENDING' AND (g.currentAmount / g.fundingGoal) >= 0.75 ORDER BY g.gigDate ASC")
    List<Gig> findGigsNearFundingGoal();
}
