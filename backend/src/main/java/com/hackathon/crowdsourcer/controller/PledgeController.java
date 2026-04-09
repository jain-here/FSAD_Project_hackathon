package com.hackathon.crowdsourcer.controller;

import com.hackathon.crowdsourcer.model.Pledge;
import com.hackathon.crowdsourcer.service.PledgeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/pledges")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
public class PledgeController {

    private final PledgeService pledgeService;

    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllPledges() {
        return ResponseEntity.ok(pledgeService.getAllPledges().stream()
            .map(this::mapPledgeToResponse).collect(Collectors.toList()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Map<String, Object>> getPledgeById(@PathVariable Long id) {
        return ResponseEntity.ok(mapPledgeToResponse(pledgeService.getPledgeById(id)));
    }

    @GetMapping("/gig/{gigId}")
    public ResponseEntity<List<Map<String, Object>>> getPledgesByGig(@PathVariable Long gigId) {
        return ResponseEntity.ok(pledgeService.getPledgesByGig(gigId).stream()
            .map(this::mapPledgeToResponse).collect(Collectors.toList()));
    }

    @GetMapping("/fan/{fanId}")
    public ResponseEntity<List<Map<String, Object>>> getPledgesByFan(@PathVariable Long fanId) {
        return ResponseEntity.ok(pledgeService.getPledgesByFan(fanId).stream()
            .map(this::mapPledgeToResponse).collect(Collectors.toList()));
    }

    @GetMapping("/density/gig/{gigId}")
    public ResponseEntity<List<Map<String, Object>>> getPledgeDensityByCity(@PathVariable Long gigId) {
        return ResponseEntity.ok(pledgeService.getPledgeDensityByCity(gigId));
    }

    @GetMapping("/density/overall")
    public ResponseEntity<List<Map<String, Object>>> getOverallPledgeDensity() {
        return ResponseEntity.ok(pledgeService.getOverallPledgeDensity());
    }

    @GetMapping("/density/region")
    public ResponseEntity<List<Map<String, Object>>> getPledgeDensityByRegion() {
        return ResponseEntity.ok(pledgeService.getPledgeDensityByRegion());
    }

    @GetMapping("/check/{gigId}/{fanId}")
    public ResponseEntity<Map<String, Boolean>> checkUserPledged(
            @PathVariable Long gigId,
            @PathVariable Long fanId) {
        Map<String, Boolean> response = new HashMap<>();
        response.put("hasPledged", pledgeService.hasUserPledged(gigId, fanId));
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> createPledge(@RequestBody Map<String, Object> request) {
        Long gigId = Long.valueOf(request.get("gigId").toString());
        Long fanId = Long.valueOf(request.get("fanId").toString());
        Double amount = Double.valueOf(request.get("amount").toString());

        Integer ticketCount = request.containsKey("ticketCount")
            ? Integer.valueOf(request.get("ticketCount").toString())
            : 1;

        String message = request.containsKey("message")
            ? (String) request.get("message")
            : null;

        Pledge pledge = pledgeService.createPledge(gigId, fanId, amount, ticketCount, message);
        return ResponseEntity.status(HttpStatus.CREATED).body(mapPledgeToResponse(pledge));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deletePledge(@PathVariable Long id) {
        pledgeService.deletePledge(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Pledge deleted successfully");
        return ResponseEntity.ok(response);
    }

    private Map<String, Object> mapPledgeToResponse(Pledge pledge) {
        Map<String, Object> m = new HashMap<>();
        m.put("id", pledge.getId());
        m.put("amount", pledge.getAmount());
        m.put("ticketCount", pledge.getTicketCount());
        m.put("message", pledge.getMessage());
        m.put("createdAt", pledge.getCreatedAt());
        m.put("gigId", pledge.getGig().getId());
        m.put("fanId", pledge.getFan().getId());
        m.put("fanName", pledge.getFan().getName());
        m.put("fanCity", pledge.getFan().getCity());
        return m;
    }
}
