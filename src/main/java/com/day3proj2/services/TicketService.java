package com.day3proj2.services;

import java.util.ArrayList;
import java.util.List;

import com.day3proj2.exceptions.InvalidAgeException;
import com.day3proj2.exceptions.InvalidPlaceException;
import com.day3proj2.models.Ticket;

public class TicketService {

    private List<Ticket> tickets = new ArrayList<>();

    public void addTicket(Ticket ticket)
            throws InvalidAgeException, InvalidPlaceException {

        validateAge(ticket.getUser().getAge());
        validateTitle(ticket.getTitle());

        tickets.add(ticket);

        System.out.println("Ticket Added Successfully");
    }

    public void displayTickets() {

        if (tickets.isEmpty()) {
            System.out.println("No Tickets Available");
            return;
        }

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
            System.out.println("----------------------");
        }
    }

    private void validateAge(int age)
            throws InvalidAgeException {

        if (age < 18) {
            throw new InvalidAgeException(
                    "User age must be 18 or above"
            );
        }
    }

    private void validateTitle(String title)
            throws InvalidPlaceException {

        if (title == null || title.trim().isEmpty()) {
            throw new InvalidPlaceException(
                    "Ticket title cannot be empty"
            );
        }
    }
}