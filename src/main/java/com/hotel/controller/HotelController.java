package com.hotel.controller;

import com.hotel.model.Client;
import com.hotel.model.Reservation;
import com.hotel.model.Room;
import com.hotel.service.HotelService;

import java.time.LocalDate;

import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ModelAttribute;

@Controller
public class HotelController {

    private HotelService hotelService = new HotelService();

    // HOME
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("rooms", hotelService.getAllRooms());
        return "home";
    }

    // Liste des clients
    @GetMapping("/clients")
    public String clients(Model model) {
        model.addAttribute("clients", hotelService.getAllClients());
        return "clients";
    }

    // GET : ajouter un client
    @GetMapping("/clients/new")
    public String showAddClientForm(Model model) {
        model.addAttribute("client", new Client("", ""));
        return "add-client";
    }

    // POST : ajouter un client
    @PostMapping("/clients")
    public String addClient(@ModelAttribute Client client, Model model) {
        if (client.getName() == null || client.getName().isBlank() || client.getEmail() == null
                || client.getEmail().isBlank()) {
            model.addAttribute("error", "Veuillez remplir les champs Nom et Email.");
            model.addAttribute("client", client);
            return "add-client";
        }
        hotelService.addClient(client);
        return "redirect:/clients";
    }

    // GET : ajouter une réservation
    @GetMapping("/reservations/new")
    public String showAddReservationForm(Model model) {
        model.addAttribute("reservation", new Reservation(null, null, LocalDate.now(), LocalDate.now().plusDays(1)));
        model.addAttribute("clients", hotelService.getAllClients());
        model.addAttribute("rooms", hotelService.getAllRooms());
        return "add-reservation";
    }

    // POST : ajouter une réservation
    @PostMapping("/reservations")
    public String addReservation(
            @RequestParam String clientEmail,
            @RequestParam int roomNumber,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate,
            Model model) {
        Client client = hotelService.getAllClients().stream()
                .filter(c -> c.getEmail().equals(clientEmail))
                .findFirst()
                .orElse(null);

        Room room = hotelService.getAllRooms().stream()
                .filter(r -> r.getNumber() == roomNumber)
                .findFirst()
                .orElse(null);

        if (client == null || room == null) {
            model.addAttribute("error", "Client ou chambre invalide.");
            return "add-reservation";
        }

        boolean success = hotelService.reserveRoom(client, room, startDate, endDate);

        if (!success) {
            model.addAttribute("error", "La chambre n'est pas disponible pour ces dates !");

            // On renvoie l'objet Reservation rempli pour "garder" les inputs
            Reservation reservation = new Reservation(room, client, startDate, endDate);
            model.addAttribute("reservation", reservation);

            model.addAttribute("clients", hotelService.getAllClients());
            model.addAttribute("rooms", hotelService.getAllRooms());
            return "add-reservation";
        }

        return success ? "redirect:/reservations" : "redirect:/reservations/new";
    }

    // Liste des réservations
    @GetMapping("/reservations")
    public String reservations(Model model) {
        model.addAttribute("reservations", hotelService.getAllReservations());
        return "reservations";
    }
}
