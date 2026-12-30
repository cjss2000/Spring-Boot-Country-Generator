package org.example.springbootcountrygenerator.starwars.enums;

public enum ErrorMessages {

    INVALID_USER_ID("The id you passed to this endpoint: //.... is invalid, try again"),
    INVALID_USER_NAME("Name not found"),
    INVALID_FILM_NAME(""),
    VALID_USER_NAME("Name found");

    private String value;

    ErrorMessages(String value){
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
