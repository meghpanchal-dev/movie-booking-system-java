package model;

import java.util.List;

public class Movie {
    private String movieName;
    private List<Show> shows;

    public Movie(String movieName, List<Show> shows) {
        this.movieName = movieName;
        this.shows = shows;
    }

    public String getMovieName() {
        return movieName;
    }

    public List<Show> getShows() {
        return shows;
    }
}