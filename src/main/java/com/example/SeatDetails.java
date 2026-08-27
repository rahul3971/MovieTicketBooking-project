package com.example;

import java.util.List;

public class SeatDetails {
    private List<Seat> seats;

    public SeatDetails(List<Seat> seats) {
        this.seats = seats;
    }

    public void displayAvailableSeats() {
        for (Seat seat : seats) {
            if (!seat.isBooked()) {
                System.out.println(seat.getSeatNumber());
            }
        }
    }

    public void bookSeat(String seatNumber) {
        for (Seat seat : seats) {
            if (seat.getSeatNumber().equals(seatNumber)) {
                seat.bookSeat();
                return;
            }
        }
        System.out.println("Seat not found");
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
