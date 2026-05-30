package model;

import java.time.LocalDate;

public class Show {
    private final String id;
    private final Movie movie;
    private final Theatre theatre;
    private final Screen screen;
    private final LocalDate date;

    public Show(String id, Movie movie, Theatre theatre, Screen screen, LocalDate date) {
        this.id = id;
        this.movie = movie;
        this.theatre = theatre;
        this.screen = screen;
        this.date = date;
    }

    public Screen getScreen() {
        return screen;
    }

    public String getId() {
        return id;
    }

    public Movie getMovie() {
        return movie;
    }

    public Theatre getTheatre() {
        return theatre;
    }

    public LocalDate getDate() {
        return date;
    }

}
