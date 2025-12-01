package com.marcusj.studyhub.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.marcusj.studyhub.entities.Card;
import com.marcusj.studyhub.services.CardService;

@RestController
@RequestMapping(value = "/card")
public class CardController {

    @Autowired CardService cardService;

    {/* Whenever I create a new card I already insert it into the correct deck */ }
    @PostMapping(value = "/createcard/{deckId}")
    public Card createCard(@RequestBody Card card, @PathVariable(name = "deckId") Long deckId ){
         return cardService.createCard(card, deckId);
    }

     {/* If the user wants to be able to see all the cards (CardList) in a deck */ }
    @GetMapping(value ="/cardsindeck/{deckId}")
    public Object cardsInDeck(@PathVariable(name = "deckId") Long deckId){
        return cardService.getCards(deckId).cardList;

    }
    
}
