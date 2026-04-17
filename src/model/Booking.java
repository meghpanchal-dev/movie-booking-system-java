package model;

import user.User;

public class Booking {
    private static int counter = 1000;

    private String ticketId;
    private User user;
    private Show show;
    private int seatNumber;

    public Booking(User user, Show show, int seatNumber) {
        this.user = user;
        this.show = show;
        this.seatNumber = seatNumber;
        this.ticketId = "TICKET-" + (++counter);
    }

    public String getTicketId() {
        return ticketId;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public Show getShow() {
        return show;
    }

    public void printTicket() {
        System.out.println("\n========================");
        System.out.println("     MOVIE TICKET");
        System.out.println("========================");
        System.out.println("Ticket ID: " + ticketId);
        System.out.println("User: " + user.getName());
        System.out.println("Show: " + show.getShowTime());
        System.out.println("Seat: " + seatNumber);
        System.out.println("========================");
    }
}