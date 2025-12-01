package com.marcusj.studyhub.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.marcusj.studyhub.entities.Deck;

//<Type of object that is being saved, data type of the ID>
@Repository
public interface DeckRepository extends JpaRepository<Deck, Long> {

    List<Deck> findByUserId(Long userId);
    
} 