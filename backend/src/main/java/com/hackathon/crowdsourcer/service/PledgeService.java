package com.hackathon.crowdsourcer.service;

import com.hackathon.crowdsourcer.model.Fan;
import com.hackathon.crowdsourcer.model.Gig;
import com.hackathon.crowdsourcer.model.Pledge;
import com.hackathon.crowdsourcer.repository.FanRepository;
import com.hackathon.crowdsourcer.repository.GigRepository;
import com.hackathon.crowdsourcer.repository.PledgeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class PledgeService {
    
    private final PledgeRepository pledgeRepository;
    private final GigRepository gigRepository;
    private final FanRepository fanRepository;
    private final GigService gigService;
    
    public List<Pledge> getAllPledges() {
        return pledgeRepository.findAll();
    }
    
    public Pledge getPledgeById(Long id) {
        return pledgeRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Pledge not found with id: " + id));
    }
    
    public List<Pledge> getPledgesByGig(Long gigId) {
        return pledgeRepository.findByGigId(gigId);
    }
    
    public List<Pledge> getPledgesByFan(Long fanId) {
        return pledgeRepository.findByFanId(fanId);
    }
    
    public List<Map<String, Object>> getPledgeDensityByCity(Long gigId) {
        return pledgeRepository.getPledgeDensityByCity(gigId);
    }
    
    public List<Map<String, Object>> getOverallPledgeDensity() {
        return pledgeRepository.getOverallPledgeDensity();
    }
    
    public List<Map<String, Object>> getPledgeDensityByRegion() {
        return pledgeRepository.getPledgeDensityByRegion();
    }
    
    public boolean hasUserPledged(Long gigId, Long fanId) {
        return pledgeRepository.hasUserPledged(gigId, fanId);
    }
    
    @Transactional
    public Pledge createPledge(Long gigId, Long fanId, Double amount, Integer ticketCount, String message) {
        Gig gig = gigRepository.findById(gigId)
            .orElseThrow(() -> new RuntimeException("Gig not found with id: " + gigId));
        
        Fan fan = fanRepository.findById(fanId)
            .orElseThrow(() -> new RuntimeException("Fan not found with id: " + fanId));
        
        // Check if gig is still accepting pledges
        if (gig.getStatus() != Gig.GigStatus.PENDING) {
            throw new RuntimeException("Gig is not accepting pledges. Status: " + gig.getStatus());
        }
        
        Pledge pledge = new Pledge();
        pledge.setGig(gig);
        pledge.setFan(fan);
        pledge.setAmount(amount);
        pledge.setTicketCount(ticketCount != null ? ticketCount : 1);
        pledge.setMessage(message);
        
        Pledge savedPledge = pledgeRepository.save(pledge);
        
        // Update gig funding
        gigService.updateGigFunding(gigId, amount);
        
        return savedPledge;
    }
    
    @Transactional
    public void deletePledge(Long id) {
        Pledge pledge = getPledgeById(id);
        
        // Update gig funding before deleting
        gigService.removePledgeFunding(pledge.getGig().getId(), pledge.getAmount());
        
        pledgeRepository.delete(pledge);
    }
}
