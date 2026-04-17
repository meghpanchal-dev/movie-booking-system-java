package service;

import model.Show;
import user.User;

public interface Bookable {
    void bookTicket(User user, Show show, int seatNumber);
}