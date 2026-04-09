package com.hackathon.crowdsourcer.service;

import com.hackathon.crowdsourcer.model.Artist;
import com.hackathon.crowdsourcer.model.Gig;
import com.hackathon.crowdsourcer.repository.ArtistRepository;
import com.hackathon.crowdsourcer.repository.GigRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class GigService {
    
    private final GigRepository gigRepository;
    private final ArtistRepository artistRepository;
    
    public List<Gig> getAllGigs() {
        return gigRepository.findAll();
    }
    
    public Gig getGigById(Long id) {
        return gigRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Gig not found with id: " + id));
    }
    
    public List<Gig> getGigsByArtist(Long artistId) {
        return gigRepository.findByArtistId(artistId);
    }
    
    public List<Gig> getGigsByStatus(Gig.GigStatus status) {
        return gigRepository.findByStatus(status);
    }
    
    public List<Gig> getPendingGigsByProgress() {
        return gigRepository.findPendingGigsOrderedByProgress();
    }
    
    public List<Gig> getGigsNearFundingGoal() {
        return gigRepository.findGigsNearFundingGoal();
    }
    
    @Transactional
    public Gig createGig(Gig gig, Long artistId) {
        Artist artist = artistRepository.findById(artistId)
            .orElseThrow(() -> new RuntimeException("Artist not found with id: " + artistId));
        
        gig.setArtist(artist);
        gig.setCurrentAmount(0.0);
        gig.setCurrentFanCount(0);
        gig.setStatus(Gig.GigStatus.PENDING);
        
        return gigRepository.save(gig);
    }
    
    @Transactional
    public Gig updateGig(Long id, Gig updatedGig) {
        Gig existingGig = getGigById(id);
        
        existingGig.setTitle(updatedGig.getTitle());
        existingGig.setDescription(updatedGig.getDescription());
        existingGig.setCity(updatedGig.getCity());
        existingGig.setRegion(updatedGig.getRegion());
        existingGig.setVenue(updatedGig.getVenue());
        existingGig.setGigDate(updatedGig.getGigDate());
        existingGig.setFundingGoal(updatedGig.getFundingGoal());
        existingGig.setMinimumFans(updatedGig.getMinimumFans());
        
        return gigRepository.save(existingGig);
    }
    
    @Transactional
    public void deleteGig(Long id) {
        Gig gig = getGigById(id);
        gigRepository.delete(gig);
    }
    
    @Transactional
    public void updateGigFunding(Long gigId, Double pledgeAmount) {
        Gig gig = getGigById(gigId);
        gig.setCurrentAmount(gig.getCurrentAmount() + pledgeAmount);
        gig.setCurrentFanCount(gig.getCurrentFanCount() + 1);
        
        // Auto-confirm if funding goal is met
        if (gig.isFundingGoalMet() && gig.getStatus() == Gig.GigStatus.PENDING) {
            gig.setStatus(Gig.GigStatus.CONFIRMED);
        }
        
        gigRepository.save(gig);
    }
    
    @Transactional
    public void removePledgeFunding(Long gigId, Double pledgeAmount) {
        Gig gig = getGigById(gigId);
        gig.setCurrentAmount(Math.max(0, gig.getCurrentAmount() - pledgeAmount));
        gig.setCurrentFanCount(Math.max(0, gig.getCurrentFanCount() - 1));
        
        // Revert to PENDING if below funding goal
        if (!gig.isFundingGoalMet() && gig.getStatus() == Gig.GigStatus.CONFIRMED) {
            gig.setStatus(Gig.GigStatus.PENDING);
        }
        
        gigRepository.save(gig);
    }
}
