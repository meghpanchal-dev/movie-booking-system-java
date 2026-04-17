package model;

import java.util.List;

public class Show {
    private String showTime;
    private List<Seat> seats;

    public Show(String showTime, List<Seat> seats) {
        this.showTime = showTime;
        this.seats = seats;
    }

    public String getShowTime() {
        return showTime;
    }

    public List<Seat> getSeats() {
        return seats;
    }
}