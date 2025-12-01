package com.marcusj.studyhub.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import com.marcusj.studyhub.entities.Card;
import com.marcusj.studyhub.entities.Deck;
import com.marcusj.studyhub.entities.User;
import com.marcusj.studyhub.repo.DeckRepository;

@Service
@Transactional(propagation = Propagation.REQUIRED, readOnly = true)
public class DeckService {

    @Autowired
    public DeckRepository deckRepository;
    @Autowired
    public UserService userService;

    public Deck createNewDeck(Deck deck, Long ownerId) {
        User user = userService.getUser(ownerId);
        deck.user = user;
        deckRepository.save(deck);
        return deck;
    }

    public Deck updateDeck(Deck deckInfo) {
        return null;
    }

    public void deleteDeck(Long deckId) {
        Deck deleteThisDeck = deckRepository.getReferenceById(deckId);
        deckRepository.delete(deleteThisDeck);
    }

    public Deck getDeck(Long deckId) {
        Deck thisDeck = deckRepository.getReferenceById(deckId);
        //System.out.println(thisDeck);
        return thisDeck;
    }

    public List<Deck> getUserDecks(Long ownerId) {
       return userService.getUser(ownerId).deckList;
        
    }
}
