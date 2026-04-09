package com.hackathon.crowdsourcer.repository;

import com.hackathon.crowdsourcer.model.Gig;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface GigProjectionRepository extends JpaRepository<Gig, Long> {

    @Query("SELECT new map(g.id as id, g.title as title, g.description as description, " +
           "g.city as city, g.region as region, g.venue as venue, g.gigDate as gigDate, " +
           "g.fundingGoal as fundingGoal, g.currentAmount as currentAmount, " +
           "g.minimumFans as minimumFans, g.currentFanCount as currentFanCount, " +
           "g.status as status, a.id as artistId, a.name as artistName) " +
           "FROM Gig g JOIN g.artist a")
    List<java.util.Map<String, Object>> findAllProjected();

    @Query("SELECT new map(g.id as id, g.title as title, g.description as description, " +
           "g.city as city, g.region as region, g.venue as venue, g.gigDate as gigDate, " +
           "g.fundingGoal as fundingGoal, g.currentAmount as currentAmount, " +
           "g.minimumFans as minimumFans, g.currentFanCount as currentFanCount, " +
           "g.status as status, a.id as artistId, a.name as artistName) " +
           "FROM Gig g JOIN g.artist a WHERE g.id = :id")
    Optional<java.util.Map<String, Object>> findByIdProjected(Long id);
}
