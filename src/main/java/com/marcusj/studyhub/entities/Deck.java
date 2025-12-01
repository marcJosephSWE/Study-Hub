package com.marcusj.studyhub.entities;

import java.time.Instant;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.*;

//Need to have this to tell Springboot that I want to save this to the db
@Entity
@Table(name = "deck")
public class Deck {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id; // deck ID

    @Column
    public String deckName;

    @Column
    public String description;

    @ManyToOne
    @JoinColumn(name = "user_id")
    @JsonIgnore
    public User user;
    
    @OneToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL, mappedBy = "deck")
    public List<Card> cardList;

    

    // @Column(updatable = false)
    // public Instant createdAt = Instant.now();
    // public Instant updatedAt;

    public Deck() {}

    @Override
    public String toString() {

        try {
            return new ObjectMapper().writerWithDefaultPrettyPrinter().writeValueAsString(this);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return super.toString();
    }
}
