package service;

import model.*;
import user.User;
import util.FileHandler;
import java.util.*;

public class BookingService implements Bookable {

    private List<Booking> bookings = new ArrayList<>();

    @Override
    public synchronized void bookTicket(User user, Show show, int seatNumber) {

        if (seatNumber <= 0 || seatNumber > show.getSeats().size()) {
            throw new RuntimeException("Invalid seat number!");
        }

        Seat seat = show.getSeats().get(seatNumber - 1);

        if (seat.isBooked()) {
            throw new RuntimeException("Seat already booked!");
        }

        seat.bookSeat();

        Booking booking = new Booking(user, show, seatNumber);
        bookings.add(booking);
        FileHandler.saveBooking(booking);

        booking.printTicket();
    }

    public void cancelTicket(String ticketId) {

        for (Booking b : bookings) {
            if (b.getTicketId().equals(ticketId)) {

                Show show = b.getShow();
                Seat seat = show.getSeats().get(b.getSeatNumber() - 1);
                seat.cancelSeat();

                bookings.remove(b);
                System.out.println("Ticket Cancelled!");
                return;
            }
        }

        System.out.println("Ticket not found!");
    }

    public void showAllBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings yet.");
            return;
        }

        for (Booking b : bookings) {
            b.printTicket();
        }
    }
}