package com.hotel.service;

import com.hotel.model.Room;
import com.hotel.model.Client;
import com.hotel.model.Reservation;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HotelService {

    private List<Room> rooms = new ArrayList<>();
    private List<Client> clients = new ArrayList<>();
    private List<Reservation> reservations = new ArrayList<>();

    // Initialisation avec chambres et clients
    public HotelService() {
        rooms.add(new Room(101, 2, 50.0));
        rooms.add(new Room(102, 4, 80.0));
        rooms.add(new Room(103, 1, 35.0));
        clients.add(new Client("John Doe", "john@doe.com"));
        clients.add(new Client("Sarah Croche", "sarah@croche.com"));
    }

    // Ajouter un client
    public void addClient(Client client) {
        clients.add(client);
    }

    // Lister les chambres
    public List<Room> getAllRooms() {
        return rooms;
    }

    // Lister les clients
    public List<Client> getAllClients() {
        return clients;
    }

    // Lister les réservations
    public List<Reservation> getAllReservations() {
        return reservations;
    }

    // Vérifier si une chambre est disponible pour une période donnée
    public boolean isRoomAvailable(Room room, LocalDate startDate, LocalDate endDate) {
        for (Reservation r : reservations) {
            if (r.getRoom().getNumber() == room.getNumber()) {
                // Vérifie chevauchement des dates
                if (!(endDate.isBefore(r.getStartDate()) || startDate.isAfter(r.getEndDate()))) {
                    return false;
                }
            }
        }
        return true;
    }

    // Réserver une chambre
    public boolean reserveRoom(Client client, Room room, LocalDate startDate, LocalDate endDate) {
        if (isRoomAvailable(room, startDate, endDate)) {
            reservations.add(new Reservation(room, client, startDate, endDate));
            return true;
        } else {
            return false;
        }
    }
}
