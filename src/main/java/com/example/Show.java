package com.example;

import java.util.List;
import java.util.ArrayList;

public class Show {
    private String showId;
    private Movie movie;
    private Theater theater;
    private List<Seat> seats;

    public Show(String showId, Movie movie, Theater theater) {
        this.showId = showId;
        this.movie = movie;
        this.theater = theater;
        this.seats = new ArrayList<>();

        for (int i = 1; i <= 5; i++) {
            this.seats.add(new Seat("A" + i));
        }
    }

    public void displayAvailableSeats() {
        System.out.println("Available Seats:");
        for (Seat seat : seats) {
            if (!seat.isBooked()) {
                System.out.println(seat.getSeatNumber());
            }
        }
    }

    public Seat getSeat(String seatNumber) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equals(seatNumber)) {
                return seat;
            }
        }
        return null;
    }
}