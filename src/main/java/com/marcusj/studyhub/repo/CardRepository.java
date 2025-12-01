package com.marcusj.studyhub.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.marcusj.studyhub.entities.Card;

//<Type of object that is being saved, data type of the ID>
@Repository
public interface CardRepository extends JpaRepository<Card, Long> {

    
} 