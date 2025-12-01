package com.marcusj.studyhub.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Propagation;

import com.marcusj.studyhub.entities.Card;
import com.marcusj.studyhub.entities.Deck;
import com.marcusj.studyhub.repo.CardRepository;
import com.marcusj.studyhub.repo.DeckRepository;

@Service
@Transactional(propagation = Propagation.REQUIRED, readOnly = true)
public class CardService {

    @Autowired
    DeckService deckService;
    @Autowired
    DeckRepository deckRepository;

    @Autowired
    CardRepository cardRepository;

    public Card createCard(Card card, Long deckId) {
        Deck deck = deckService.getDeck(deckId);
        card.deck = deck;
        System.out.println(card);
        card = cardRepository.save(card);
        return card;
    }

    public Deck getCards(Long deckId) {
        //System.out.println("hekkkkkkkkkkkkkkkkkkkkkko");
        Deck deck = deckService.getDeck(deckId);
        //System.out.println(deck.cardList);
        return deck;
    }

}
