package com.marcusj.studyhub.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class UserSignUpData {
    public String firstName;
    public String lastName;
    public String email;
    public String password;
    public String passwordConf;
    public String birthday;
    
    @Override
    public String toString() {
        
        try {
            return new ObjectMapper().writer().writeValueAsString(this);
        } catch (JsonProcessingException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }
        return super.toString();
    }
}