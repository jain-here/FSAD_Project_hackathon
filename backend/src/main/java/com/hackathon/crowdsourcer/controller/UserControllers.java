package com.hackathon.crowdsourcer.controller;

import com.hackathon.crowdsourcer.model.Artist;
import com.hackathon.crowdsourcer.model.Fan;
import com.hackathon.crowdsourcer.repository.ArtistRepository;
import com.hackathon.crowdsourcer.repository.FanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/artists")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
class ArtistController {
    
    private final ArtistRepository artistRepository;
    
    @GetMapping
    public ResponseEntity<List<Artist>> getAllArtists() {
        return ResponseEntity.ok(artistRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Artist> getArtistById(@PathVariable Long id) {
        return artistRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Artist> createArtist(@RequestBody Artist artist) {
        Artist saved = artistRepository.save(artist);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Artist> updateArtist(@PathVariable Long id, @RequestBody Artist artist) {
        return artistRepository.findById(id)
            .map(existing -> {
                existing.setName(artist.getName());
                existing.setGenre(artist.getGenre());
                existing.setBio(artist.getBio());
                return ResponseEntity.ok(artistRepository.save(existing));
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteArtist(@PathVariable Long id) {
        artistRepository.deleteById(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Artist deleted successfully");
        return ResponseEntity.ok(response);
    }
}

@RestController
@RequestMapping("/api/fans")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:3000")
class FanController {
    
    private final FanRepository fanRepository;
    
    @GetMapping
    public ResponseEntity<List<Fan>> getAllFans() {
        return ResponseEntity.ok(fanRepository.findAll());
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Fan> getFanById(@PathVariable Long id) {
        return fanRepository.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }
    
    @PostMapping
    public ResponseEntity<Fan> createFan(@RequestBody Fan fan) {
        Fan saved = fanRepository.save(fan);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Fan> updateFan(@PathVariable Long id, @RequestBody Fan fan) {
        return fanRepository.findById(id)
            .map(existing -> {
                existing.setName(fan.getName());
                existing.setCity(fan.getCity());
                existing.setRegion(fan.getRegion());
                return ResponseEntity.ok(fanRepository.save(existing));
            })
            .orElse(ResponseEntity.notFound().build());
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> deleteFan(@PathVariable Long id) {
        fanRepository.deleteById(id);
        Map<String, String> response = new HashMap<>();
        response.put("message", "Fan deleted successfully");
        return ResponseEntity.ok(response);
    }
}
