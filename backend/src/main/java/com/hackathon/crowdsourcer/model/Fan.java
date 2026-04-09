package com.hackathon.crowdsourcer.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "fans")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Fan {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String city;
    
    @Column(nullable = false)
    private String region; // State/Province for geographic analysis
    
    @OneToMany(mappedBy = "fan", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonIgnore
    private List<Pledge> pledges = new ArrayList<>();
}
