package com.hackathon.crowdsourcer.controller;

import com.hackathon.crowdsourcer.model.Gig;
import com.hackathon.crowdsourcer.service.GigService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/gigs")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class GigController {
    
    private final GigService gigService;
    
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllGigs() {
        return ResponseEntity.ok(gigService.getAllGigs().stream()
            .map(g -> {
                Map<String, Object> m = new HashMap<>();
                m.put("id", g.getId());
                m.put("title", g.getTitle());
                m.put("description", g.getDescription());
                m.put("city", g.getCity());
                m.put("region", g.getRegion());
                m.put("venue", g.getVenue());
                m.put("gigDate", g.getGigDate());
                m.put("fundingGoal", g.getFundingGoal());
                m.put("currentAmount", g.getCurrentAmount());
                m.put("minimumFans", g.getMinimumFans());
                m.put("currentFanCount", g.getCurrentFanCount());
                m.put("status", g.getStatus().toString());
                m.put("fundingProgress", (g.getCurrentAmount() / g.getFundingGoal()) * 100);
                m.put("artistId", g.getArtist().getId());
                m.put("artistName", g.getArtist().getName());
                return m;
            })
            .collect(Collectors.toList()));
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getGigById(@PathVariable Long id) {
        Gig g = gigService.getGigById(id);
        Map<String, Object> m = new HashMap<>();
        m.put("id", g.getId());
        m.put("title", g.getTitle());
        m.put("description", g.getDescription());
        m.put("city", g.getCity());
        m.put("region", g.getRegion());
        m.put("venue", g.getVenue());
        m.put("gigDate", g.getGigDate());
        m.put("fundingGoal", g.getFundingGoal());
        m.put("currentAmount", g.getCurrentAmount());
        m.put("minimumFans", g.getMinimumFans());
        m.put("currentFanCount", g.getCurrentFanCount());
        m.put("status", g.getStatus().toString());
        m.put("fundingProgress", (g.getCurrentAmount() / g.getFundingGoal()) * 100);
        m.put("artistId", g.getArtist().getId());
        m.put("artistName", g.getArtist().getName());
        return ResponseEntity.ok(m);
    }

    @GetMapping("/artist/{artistId}")
    public ResponseEntity<List<Map<String, Object>>> getGigsByArtist(@PathVariable Long artistId) {
        return ResponseEntity.ok(gigService.getGigsByArtist(artistId).stream()
            .map(g -> {
                Map<String, Object> m = new HashMap<>();
                m.put("id", g.getId());
                m.put("title", g.getTitle());
                m.put("description", g.getDescription());
                m.put("city", g.getCity());
                m.put("region", g.getRegion());
                m.put("venue", g.getVenue());
                m.put("gigDate", g.getGigDate());
                m.put("fundingGoal", g.getFundingGoal());
                m.put("currentAmount", g.getCurrentAmount());
                m.put("minimumFans", g.getMinimumFans());
                m.put("currentFanCount", g.getCurrentFanCount());
                m.put("status", g.getStatus().toString());
                m.put("fundingProgress", (g.getCurrentAmount() / g.getFundingGoal()) * 100);
                m.put("artistId", g.getArtist().getId());
                m.put("artistName", g.getArtist().getName());
                return m;
            })
            .collect(Collectors.toList()));
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<Map<String, Object>>> getGigsByStatus(@PathVariable String status) {
        Gig.GigStatus gigStatus = Gig.GigStatus.valueOf(status.toUpperCase());
        return ResponseEntity.ok(gigService.getGigsByStatus(gigStatus).stream()
            .map(g -> {
                Map<String, Object> m = new HashMap<>();
                m.put("id", g.getId());
                m.put("title", g.getTitle());
                m.put("description", g.getDescription());
                m.put("city", g.getCity());
                m.put("region", g.getRegion());
                m.put("venue", g.getVenue());
                m.put("gigDate", g.getGigDate());
                m.put("fundingGoal", g.getFundingGoal());
                m.put("currentAmount", g.getCurrentAmount());
                m.put("minimumFans", g.getMinimumFans());
                m.put("currentFanCount", g.getCurrentFanCount());
                m.put("status", g.getStatus().toString());
                m.put("fundingProgress", (g.getCurrentAmount() / g.getFundingGoal()) * 100);
                m.put("artistId", g.getArtist().getId());
                m.put("artistName", g.getArtist().getName());
                return m;
            })
            .collect(Collectors.toList()));
    }

    @GetMapping("/trending")
    public ResponseEntity<List<Map<String, Object>>> getTrendingGigs() {
        return ResponseEntity.ok(gigService.getPendingGigsByProgress().stream()
            .map(g -> {
                Map<String, Object> m = new HashMap<>();
                m.put("id", g.getId());
                m.put("title", g.getTitle());
                m.put("description", g.getDescription());
                m.put("city", g.getCity());
                m.put("region", g.getRegion());
                m.put("venue", g.getVenue());
                m.put("gigDate", g.getGigDate());
                m.put("fundingGoal", g.getFundingGoal());
                m.put("currentAmount", g.getCurrentAmount());
                m.put("minimumFans", g.getMinimumFans());
                m.put("currentFanCount", g.getCurrentFanCount());
                m.put("status", g.getStatus().toString());
                m.put("fundingProgress", (g.getCurrentAmount() / g.getFundingGoal()) * 100);
                m.put("artistId", g.getArtist().getId());
                m.put("artistName", g.getArtist().getName());
                return m;
            })
            .collect(Collectors.toList()));
    }

    @GetMapping("/near-goal")
    public ResponseEntity<List<Map<String, Object>>> getGigsNearGoal() {
        return ResponseEntity.ok(gigService.getGigsNearFundingGoal().stream()
            .map(g -> {
                Map<String, Object> m = new HashMap<>();
                m.put("id", g.getId());
                m.put("title", g.getTitle());
                m.put("description", g.getDescription());
                m.put("city", g.getCity());
                m.put("region", g.getRegion());
                m.put("venue", g.getVenue());
                m.put("gigDate", g.getGigDate());
                m.put("fundingGoal", g.getFundingGoal());
                m.put("currentAmount", g.getCurrentAmount());
                m.put("minimumFans", g.getMinimumFans());
                m.put("currentFanCount", g.getCurrentFanCount());
                m.put("status", g.getStatus().toString());
                m.put("fundingProgress", (g.getCurrentAmount() / g.getFundingGoal()) * 100);
                m.put("artistId", g.getArtist().getId());
                m.put("artistName", g.getArtist().getName());
                return m;
            })
            .collect(Collectors.toList()));
    }
    
    @PostMapping
    public ResponseEntity<Map<String, Object>> createGig(@RequestBody Map<String, Object> request) {
        Long artistId = Long.valueOf(request.get("artistId").toString());

        Gig gig = new Gig();
        gig.setTitle((String) request.get("title"));
        gig.setDescription((String) request.get("description"));
        gig.setCity((String) request.get("city"));
        gig.setRegion((String) request.get("region"));
        gig.setVenue((String) request.get("venue"));
        gig.setGigDate(java.time.LocalDate.parse((String) request.get("gigDate")));
        gig.setFundingGoal(Double.valueOf(request.get("fundingGoal").toString()));

        if (request.containsKey("minimumFans")) {
            gig.setMinimumFans(Integer.valueOf(request.get("minimumFans").toString()));
        } else {
            gig.setMinimumFans(50);
        }

        Gig createdGig = gigService.createGig(gig, artistId);
        Map<String, Object> m = new HashMap<>();
        m.put("id", createdGig.getId());
        m.put("title", createdGig.getTitle());
        m.put("description", createdGig.getDescription());
        m.put("city", createdGig.getCity());
        m.put("region", createdGig.getRegion());
        m.put("venue", createdGig.getVenue());
        m.put("gigDate", createdGig.getGigDate());
        m.put("fundingGoal", createdGig.getFundingGoal());
        m.put("currentAmount", createdGig.getCurrentAmount());
        m.put("minimumFans", createdGig.getMinimumFans());
        m.put("currentFanCount", createdGig.getCurrentFanCount());
        m.put("status", createdGig.getStatus().toString());
        m.put("fundingProgress", (createdGig.getCurrentAmount() / createdGig.getFundingGoal()) * 100);
        m.put("artistId", createdGig.getArtist().getId());
        m.put("artistName", createdGig.getArtist().getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(m);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> updateGig(@PathVariable Long id, @RequestBody Gig gig) {
        Gig updatedGig = gigService.updateGig(id, gig);
        Map<String, Object> m = new HashMap<>();
        m.put("id", updatedGig.getId());
        m.put("title", updatedGig.getTitle());
        m.put("description", updatedGig.getDescription());
        m.put("city", updatedGig.getCity());
        m.put("region", updatedGig.getRegion());
        m.put("venue", updatedGig.getVenue());
        m.put("gigDate", updatedGig.getGigDate());
        m.put("fundingGoal", updatedGig.getFundingGoal());
        m.put("currentAmount", updatedGig.getCurrentAmount());
        m.put("minimumFans", updatedGig.getMinimumFans());
        m.put("currentFanCount", updatedGig.getCurrentFanCount());
        m.put("status", updatedGig.getStatus().toString());
        m.put("fundingProgress", (updatedGig.getCurrentAmount() / updatedGig.getFundingGoal()) * 100);
        m.put("artistId", updatedGig.getArtist().getId());
        m.put("artistName", updatedGig.getArtist().getName());
        return ResponseEntity.ok(m);
    }

    @PutMapping("/{id}/confirm")
    public ResponseEntity<Map<String, Object>> confirmGig(@PathVariable Long id) {
        Gig gig = gigService.getGigById(id);
        gig.setStatus(Gig.GigStatus.CONFIRMED);
        gigService.updateGig(id, gig);

        Map<String, Object> m = new HashMap<>();
        m.put("id", gig.getId());
        m.put("title", gig.getTitle());
        m.put("status", gig.getStatus().toString());
        m.put("message", "Gig confirmed!");
        return ResponseEntity.ok(m);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteGig(@PathVariable Long id) {
        gigService.deleteGig(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Gig deleted successfully");
        return ResponseEntity.ok(response);
    }
}
