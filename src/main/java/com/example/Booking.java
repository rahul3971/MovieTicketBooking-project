package com.example;

public class Booking {
    private String bookingId;
    private User user;
    private Show show;
    private Seat seat;

    public Booking(String bookingId, User user, Show show, Seat seat) {
        this.bookingId = bookingId;
        this.user = user;
        this.show = show;
        this.seat = seat;
    }

    public void confirmBooking() {
        if (seat.isBooked()) {
            System.out.println("Booking Confirmed!");
            System.out.println("Booking ID: " + bookingId);
            System.out.println("User: " + user.getName());
            System.out.println("Seat: " + seat.getSeatNumber());
        } else {
            System.out.println("Seat not booked yet. Cannot confirm.");
        }
    }
}