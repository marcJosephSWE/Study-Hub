package com.marcusj.studyhub.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.marcusj.studyhub.entities.User;
import com.marcusj.studyhub.model.UserData;
import com.marcusj.studyhub.model.UserSignInData;
import com.marcusj.studyhub.model.UserSignUpData;

import com.marcusj.studyhub.services.UserService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping(value = "/user")
public class UserController {

    @Autowired
    public UserService userService;

    @PostMapping("/signup")
    public User createUser(@RequestBody UserSignUpData userSignUpData) {
        return userService.createUser(userSignUpData);
    }

    @PostMapping("/signin")
    public String signInUser(@RequestBody UserSignInData userSignInData) {

        User thisUser = userService.signUserIn(userSignInData);
        return thisUser.password;
    }

    @GetMapping(value = "/{userId}")
    public Object getUser(@PathVariable(name = "userId") Long userID) {
       return userService.getUser(userID);
    }

    @DeleteMapping(value = "/{userId}")
    public String deleteUser(@PathVariable(name = "userId") Long userID) {
        String message;
        message = userService.deleteUser(userID);
        return message;
    }

    @PutMapping("/updateuser")
    public String updateUser(@RequestBody UserData updatedUser) {
        String message = userService.updateUser(updatedUser);
        return message;
    }
}
