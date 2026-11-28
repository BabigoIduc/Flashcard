package flashcard.Model;//package com.example.flashcard;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class User implements Serializable {
    private String username;
    private String password;
    private List<Deck> deckList;
    //private Settings settings;

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.deckList = new ArrayList<>();
        //this.settings = new Settings();
    }

    public String getUsername() { return username; }

    //Encapsulate password
    public boolean checkPassword(String inputPassword) {
        return this.password != null && this.password.equals(inputPassword);
    }
    public List<Deck> getDeckList() { return deckList; }
    // public Settings getSettings() { return settings; }
}