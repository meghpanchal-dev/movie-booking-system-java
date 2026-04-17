package main;

import model.*;
import service.BookingService;
import user.Customer;

import java.util.*;

public class Main {

    public static List<Seat> createSeats() {
        List<Seat> seats = new ArrayList<>();
        for (int i = 1; i <= 10; i++) {
            seats.add(new Seat(i));
        }
        return seats;
    }

    // ================= CUSTOMER =================
    public static void handleCustomer(Scanner sc, List<Movie> movies, BookingService service) {

        sc.nextLine();
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        Customer user = new Customer(name);

        System.out.println("\n1. Book Ticket");
        System.out.println("2. Cancel Ticket");
        System.out.print("Enter choice: ");
        int option = sc.nextInt();

        if (option == 2) {
            sc.nextLine();
            System.out.print("Enter Ticket ID: ");
            String id = sc.nextLine();
            service.cancelTicket(id);
            return;
        }

        // Show movies
        System.out.println("\nAvailable Movies:");
        for (int i = 0; i < movies.size(); i++) {
            System.out.println((i + 1) + ". " + movies.get(i).getMovieName());
        }

        System.out.print("Select movie: ");
        int movieChoice = sc.nextInt();
        Movie selectedMovie = movies.get(movieChoice - 1);

        List<Show> shows = selectedMovie.getShows();

        // Show timings
        System.out.println("\nSelect Show:");
        for (int i = 0; i < shows.size(); i++) {
            System.out.println((i + 1) + ". " + shows.get(i).getShowTime());
        }

        int showChoice = sc.nextInt();
        Show selectedShow = shows.get(showChoice - 1);

        // Seat Layout
        System.out.println("\nSeat Layout:");
        int count = 0;

        for (Seat s : selectedShow.getSeats()) {
            if (s.isBooked()) {
                System.out.print("[X] ");
            } else {
                System.out.print("[" + s.getSeatNumber() + "] ");
            }

            count++;
            if (count % 5 == 0)
                System.out.println();
        }

        // Select seat
        System.out.print("\nEnter seat number: ");
        int seatNumber = sc.nextInt();

        try {
            service.bookTicket(user, selectedShow, seatNumber);
            System.out.println("Booking Successful!");
        } catch (Exception e) {
            System.out.println("Error!" + e.getMessage());
        }
    }

    // ================= ADMIN =================
    public static void handleAdmin(Scanner sc, List<Movie> movies, BookingService service) {

        final String ADMIN_PASS = "root";

        sc.nextLine();
        System.out.print("Enter admin password: ");
        String pass = sc.nextLine();

        if (!pass.equals(ADMIN_PASS)) {
            System.out.println("Wrong Password!");
            return;
        }

        System.out.println("Access Granted");

        while (true) {
            System.out.println("\n===== ADMIN PANEL =====");
            System.out.println("1. Add Movie");
            System.out.println("2. Delete Movie");
            System.out.println("3. Add Show");
            System.out.println("4. Delete Show");
            System.out.println("5. View All Bookings");
            System.out.println("6. View Saved File Data");
            System.out.println("7. Back");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter movie name: ");
                    String movieName = sc.nextLine();
                    movies.add(new Movie(movieName, new ArrayList<>()));
                    System.out.println("Movie added!");
                    break;

                case 2:
                    for (int i = 0; i < movies.size(); i++) {
                        System.out.println((i + 1) + ". " + movies.get(i).getMovieName());
                    }

                    System.out.print("Select movie to delete: ");
                    int delMovie = sc.nextInt();
                    movies.remove(delMovie - 1);
                    System.out.println("Movie deleted!");
                    break;

                case 3:
                    for (int i = 0; i < movies.size(); i++) {
                        System.out.println((i + 1) + ". " + movies.get(i).getMovieName());
                    }

                    System.out.print("Select movie: ");
                    int mIndex = sc.nextInt();

                    System.out.print("Enter show time: ");
                    sc.nextLine();
                    String time = sc.nextLine();

                    movies.get(mIndex - 1).getShows().add(
                            new Show(time, createSeats()));

                    System.out.println("Show added!");
                    break;

                case 4:
                    for (int i = 0; i < movies.size(); i++) {
                        System.out.println((i + 1) + ". " + movies.get(i).getMovieName());
                    }

                    System.out.print("Select movie: ");
                    int mIdx = sc.nextInt();

                    List<Show> shows = movies.get(mIdx - 1).getShows();

                    for (int i = 0; i < shows.size(); i++) {
                        System.out.println((i + 1) + ". " + shows.get(i).getShowTime());
                    }

                    System.out.print("Select show to delete: ");
                    int sIdx = sc.nextInt();

                    shows.remove(sIdx - 1);
                    System.out.println("Show deleted!");
                    break;

                case 5:
                    service.showAllBookings();
                    break;

                case 6:
                    util.FileHandler.readBookings();
                    break;

                case 7:
                    return;
            }
        }
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookingService service = new BookingService();

        List<Movie> movies = new ArrayList<>();

        movies.add(new Movie("Spider-Man: Brand New Day", Arrays.asList(
                new Show("6 PM", createSeats()),
                new Show("9 PM", createSeats()))));

        movies.add(new Movie("Dhurandhar: The Revenge", Arrays.asList(
                new Show("5 PM", createSeats()),
                new Show("8 PM", createSeats()))));

        while (true) {

            System.out.println("\n===== MOVIE BOOKING SYSTEM =====");
            System.out.println("1. Customer");
            System.out.println("2. Admin");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int roleChoice = sc.nextInt();

            if (roleChoice == 3) {
                System.out.println("Thank you!");
                break;
            }

            if (roleChoice == 1) {
                handleCustomer(sc, movies, service);
            }

            else if (roleChoice == 2) {
                handleAdmin(sc, movies, service);
            }
        }

        sc.close();
    }
}