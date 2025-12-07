package com.hotel.model;

import java.time.LocalDate;

public class Reservation {

    private Room room;
    private Client client;
    private LocalDate startDate;
    private LocalDate endDate;

    public Reservation() {
    }

    // Constructeur
    public Reservation(Room room, Client client, LocalDate startDate, LocalDate endDate) {
        this.room = room;
        this.client = client;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    // Getters
    public Room getRoom() {
        return room;
    }

    public Client getClient() {
        return client;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    // Setters
    public void setRoom(Room room) {
        this.room = room;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }

    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }

    // Affichage d'une réservation
    @Override
    public String toString() {
        return "Réservation : " + room + " pour " + client + " du " + startDate + " au " + endDate;
    }
}
