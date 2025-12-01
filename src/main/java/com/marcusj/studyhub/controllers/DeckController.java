package com.marcusj.studyhub.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.marcusj.studyhub.entities.Deck;
import com.marcusj.studyhub.services.DeckService;

@RestController
@RequestMapping(value = "/deck")
public class DeckController {
    // Injecting my controller with my deckService
    @Autowired
    public DeckService deckService;

    //This API will only take in the name of the deck and the description of the deck. It will use the owners ID to get the owners name
    @PostMapping(value = "/createdeck/{ownerId}")
    public Deck createNewDeck(@RequestBody Deck newDeckInfo, @PathVariable(name = "ownerId") Long ownerId) {
        Deck newDeck = deckService.createNewDeck(newDeckInfo, ownerId);
        return newDeck;
    }

    @DeleteMapping(value = "delete/{deckId}")
    public String deleteDeck(@PathVariable(name = "deckId") Long deckId) {
        deckService.deleteDeck(deckId);

        return "Your Deck has been deleted!";
    }

    @GetMapping(value ="/{userId}")
    public List<Deck> getUserDecks(@PathVariable(name = "userId")Long userId){
        
        return deckService.getUserDecks(userId);

    }

}
