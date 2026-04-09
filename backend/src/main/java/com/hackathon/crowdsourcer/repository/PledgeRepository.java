package com.hackathon.crowdsourcer.repository;

import com.hackathon.crowdsourcer.model.Pledge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface PledgeRepository extends JpaRepository<Pledge, Long> {
    
    List<Pledge> findByGigId(Long gigId);
    
    List<Pledge> findByFanId(Long fanId);
    
    // Get pledge density by city for a specific gig
    @Query("SELECT f.city as city, f.region as region, COUNT(p) as pledgeCount, SUM(p.amount) as totalAmount " +
           "FROM Pledge p JOIN p.fan f WHERE p.gig.id = :gigId " +
           "GROUP BY f.city, f.region ORDER BY pledgeCount DESC")
    List<Map<String, Object>> getPledgeDensityByCity(@Param("gigId") Long gigId);
    
    // Get overall pledge density across all gigs
    @Query("SELECT f.city as city, f.region as region, COUNT(p) as pledgeCount, SUM(p.amount) as totalAmount " +
           "FROM Pledge p JOIN p.fan f " +
           "GROUP BY f.city, f.region ORDER BY pledgeCount DESC")
    List<Map<String, Object>> getOverallPledgeDensity();
    
    // Get pledge density by region
    @Query("SELECT f.region as region, COUNT(p) as pledgeCount, SUM(p.amount) as totalAmount " +
           "FROM Pledge p JOIN p.fan f " +
           "GROUP BY f.region ORDER BY pledgeCount DESC")
    List<Map<String, Object>> getPledgeDensityByRegion();
    
    // Check if fan already pledged to a gig
    @Query("SELECT CASE WHEN COUNT(p) > 0 THEN true ELSE false END FROM Pledge p WHERE p.gig.id = :gigId AND p.fan.id = :fanId")
    boolean hasUserPledged(@Param("gigId") Long gigId, @Param("fanId") Long fanId);
}
