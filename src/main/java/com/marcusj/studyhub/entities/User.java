package com.marcusj.studyhub.entities;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
//Ask my dad what this means again

/*User enters data in a form

Backend receives it → creates a User object

userRepository.save(user) stores it in the database

You never write SQL manually */

//This tells my application that I want this class to be mapped to a data table. Think of this of informaton that I want to stiore. Not everything I collect from the user needs to be stores (think of ID or SS just for auth)
@Entity
// This tells my application what table this class should be mapped to. In this
// case it is mapped to my class of User. I can pass in a name but if I dont it
// auto names it the same as my class
@Table(name = "USER_INFO")
public class User {

    // So I need a way to track each user in my table. @ID Is telling my JPA that
    // the var id will be how I idenfity user 1 from user 2
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    // Making the ID a data type of a long
    public Long id;

    // @Colum allows me to change the name of the column so that way I can identify
    @Column(name = "email")
    public String email;

    @Column(name = "password")
    public String password;

    @Column(name = "firstName")
    public String firstName;

    @Column(name = "lastName")
    public String lastName;

    @Column(name = "birthday")
    public String birthday;

   @OneToMany(cascade = CascadeType.ALL, mappedBy = "user")
    public List<Deck> deckList = new ArrayList<>();



    // I need to have a empty construtor in my class. JPA loads data from my data
    // base so it needs to have a empty one. Ask my dad when does this get used
    public User() {}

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
    // OnetoMany and ManytoOne relations are important for mapping talk to dad later
    // more about this

    //List of decks from user
    //List of cards from a deck
}
