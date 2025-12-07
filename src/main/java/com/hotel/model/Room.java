package com.hotel.model;

public class Room {

    private int number;
    private int capacity;
    private double pricePerNight;

    // Constructeur
    public Room(int number, int capacity, double pricePerNight) {
        this.number = number;
        this.capacity = capacity;
        this.pricePerNight = pricePerNight;
    }

    // Getters
    public int getNumber() {
        return number;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    // Setters
    public void setNumber(int number) {
        this.number = number;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    // Afficher les informations d'une chambre
    @Override
    public String toString() {
        return "Chambre " + number + " (" + capacity + " pers) - " + pricePerNight + "€/nuit";
    }
}
