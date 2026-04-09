package com.hackathon.crowdsourcer.service;

import com.hackathon.crowdsourcer.model.Artist;
import com.hackathon.crowdsourcer.model.Fan;
import com.hackathon.crowdsourcer.repository.ArtistRepository;
import com.hackathon.crowdsourcer.repository.FanRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
class ArtistService {
    
    private final ArtistRepository artistRepository;
    
    public List<Artist> getAllArtists() {
        return artistRepository.findAll();
    }
    
    public Artist getArtistById(Long id) {
        return artistRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Artist not found with id: " + id));
    }
    
    public Artist getArtistByEmail(String email) {
        return artistRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Artist not found with email: " + email));
    }
    
    @Transactional
    public Artist createArtist(Artist artist) {
        if (artistRepository.existsByEmail(artist.getEmail())) {
            throw new RuntimeException("Artist with email " + artist.getEmail() + " already exists");
        }
        return artistRepository.save(artist);
    }
    
    @Transactional
    public Artist updateArtist(Long id, Artist updatedArtist) {
        Artist existingArtist = getArtistById(id);
        
        existingArtist.setName(updatedArtist.getName());
        existingArtist.setGenre(updatedArtist.getGenre());
        existingArtist.setBio(updatedArtist.getBio());
        
        return artistRepository.save(existingArtist);
    }
    
    @Transactional
    public void deleteArtist(Long id) {
        Artist artist = getArtistById(id);
        artistRepository.delete(artist);
    }
}

@Service
@RequiredArgsConstructor
class FanService {
    
    private final FanRepository fanRepository;
    
    public List<Fan> getAllFans() {
        return fanRepository.findAll();
    }
    
    public Fan getFanById(Long id) {
        return fanRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Fan not found with id: " + id));
    }
    
    public Fan getFanByEmail(String email) {
        return fanRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("Fan not found with email: " + email));
    }
    
    @Transactional
    public Fan createFan(Fan fan) {
        if (fanRepository.existsByEmail(fan.getEmail())) {
            throw new RuntimeException("Fan with email " + fan.getEmail() + " already exists");
        }
        return fanRepository.save(fan);
    }
    
    @Transactional
    public Fan updateFan(Long id, Fan updatedFan) {
        Fan existingFan = getFanById(id);
        
        existingFan.setName(updatedFan.getName());
        existingFan.setCity(updatedFan.getCity());
        existingFan.setRegion(updatedFan.getRegion());
        
        return fanRepository.save(existingFan);
    }
    
    @Transactional
    public void deleteFan(Long id) {
        Fan fan = getFanById(id);
        fanRepository.delete(fan);
    }
}
