package com.day3proj2;

import java.util.Scanner;

import com.day3proj2.exceptions.InvalidAgeException;
import com.day3proj2.exceptions.InvalidPlaceException;
import com.day3proj2.models.Ticket;
import com.day3proj2.models.User;
import com.day3proj2.services.LoggerService;
import com.day3proj2.services.TicketService;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        TicketService ticketService = new TicketService();

        int choice;

        do {

            System.out.println("\n===== Ticket System =====");
            System.out.println("1. Add Ticket");
            System.out.println("2. List Tickets");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    try {

                        System.out.print("Enter Ticket ID: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Ticket Title: ");
                        String title = scanner.nextLine();

                        System.out.print("Enter User Name: ");
                        String name = scanner.nextLine();

                        System.out.print("Enter User Age: ");
                        int age = scanner.nextInt();

                        User user = new User(name, age);

                        Ticket ticket = new Ticket(id, title, user);

                        ticketService.addTicket(ticket);

                    } catch (InvalidAgeException |
                             InvalidPlaceException e) {

                        System.out.println("Error: " + e.getMessage());

                        LoggerService.logError(e.getMessage());

                    } catch (Exception e) {

                        System.out.println("Invalid Input");

                        LoggerService.logError(e.getMessage());

                        scanner.nextLine();
                    }

                    break;

                case 2:

                    ticketService.displayTickets();

                    break;

                case 3:

                    System.out.println("Exiting Application");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 3);

        scanner.close();
    }
}