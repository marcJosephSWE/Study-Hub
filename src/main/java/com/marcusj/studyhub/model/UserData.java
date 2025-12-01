package com.marcusj.studyhub.model;

public class UserData {
    public Long id;

    public String firstName;

    public String lastName;

    public String email;

    public String password;

    public String birthday;

    @Override
    public String toString() {
        return String.format(
                "{This is my toString\n" +
                        "  \"id\": %d,\n" +
                        "  \"firstName\": \"%s\",\n" +
                        "  \"lastName\": \"%s\",\n" +
                        "  \"email\": \"%s\",\n" +
                        "  \"password\": \"%s\",\n" +
                        "  \"birthday\": \"%s\"\n" +
                        "ToooSTRInggg}",
                id, firstName, lastName, email, password, birthday);
    }
}
