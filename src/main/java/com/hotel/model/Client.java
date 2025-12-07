package com.hotel.model;

public class Client {

    private String name;
    private String email;

    // Constructeur
    public Client(String name, String email) {
        this.name = name;
        this.email = email;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Affichage du client
    @Override
    public String toString() {
        return name + " (" + email + ")";
    }
}
