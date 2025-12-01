package com.marcusj.studyhub.services;

import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
//C-Create
//R- Read or get
//U- Update
//D- Delete

import com.marcusj.studyhub.entities.Deck;
import com.marcusj.studyhub.entities.User;
import com.marcusj.studyhub.model.UserData;
import com.marcusj.studyhub.model.UserSignInData;
import com.marcusj.studyhub.model.UserSignUpData;
import com.marcusj.studyhub.repo.UserRepository;

//Have to give it a tag of service (what can I do to the class User)
//ANYTHING that has to do with the user (login,logout, etc)
@Service
public class UserService {
    List<User> users = new ArrayList<>();

    // This tells Spring to please inject my Object of UserRepository here and make
    // it avalibale in this class
    @Autowired
    public UserRepository userRepository;

    // This is where I save the information to the database
    public User createUser(UserSignUpData userSignUpData) {

        // Creating a new user (the data that will be stored in DB)
        User user = new User();

        // Mapping all the information that I need to a user class
        user.firstName = userSignUpData.firstName;
        user.lastName = userSignUpData.lastName;
        user.email = userSignUpData.email;
        user.birthday = userSignUpData.birthday;

        // This is not want you want to do (to update later the correct way)
        user.password = userSignUpData.password;
        // users.add(user) ;
        // saving the user into my DB
        user = userRepository.save(user);
        return user;
    }

    public User signUserIn(UserSignInData userSignInData) {

        User thisUser = userRepository.findByEmail(userSignInData.email);
        return thisUser;
    }

    public User getUser(Long userID) {
        return userRepository.getReferenceById(userID);
    }

    public List<Deck> usersDecks(Long userId) {

        User user = userRepository.getReferenceById(userId);

        return null;
    }

    public String updateUser(UserData userData) {

        User thisUser = userRepository.findById(userData.id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        thisUser.firstName = userData.firstName;
        thisUser.lastName = userData.lastName;
        thisUser.birthday = userData.birthday;
        thisUser.password = userData.password;

        // Need to save it into the data base
        userRepository.save(thisUser);

        return "Your account info has been updated sucessfully";
    }

    public String deleteUser(Long userID) {
        // Try to find the user first (Returns a optional User)
        User tempUser = userRepository.findById(userID)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + userID));
        // Delete the user
        userRepository.delete(tempUser);

        // Verify deletion (optional check)
        boolean stillExists = userRepository.findById(userID).isPresent();

        if (!stillExists) {
            return "The user has been deleted";
        } else {
            return "The user could not be deleted";
        }
    }
}
