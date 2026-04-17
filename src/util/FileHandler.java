package util;

import model.Booking;
import java.io.*;

public class FileHandler {

    private static final String FILE_NAME = "bookings.txt";

    public static void saveBooking(Booking booking) {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_NAME, true))) {

            bw.write(
                    booking.getTicketId() + "," +
                    booking.getSeatNumber() + "," +
                    booking.getShow().getShowTime()
            );
            bw.newLine();

        } catch (IOException e) {
            System.out.println("Error saving booking!");
        }
    }

    public static void readBookings() {
        try (BufferedReader br = new BufferedReader(new FileReader(FILE_NAME))) {

            String line;
            System.out.println("\nSAVED BOOKINGS:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {
            System.out.println("No previous bookings found.");
        }
    }
}