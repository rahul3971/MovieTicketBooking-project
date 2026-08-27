package com.example;

public class Seat {
    private String seatNumber;
    private boolean isBooked;

    public Seat(String seatNumber) {
        this.seatNumber = seatNumber;
        this.isBooked = false;
    }

    public void bookSeat() {
        if (isBooked) {
            System.out.println("Seat already booked");
        } else {
            isBooked = true;
            System.out.println("Seat booked successfully");
        }
    }

    public boolean isBooked() {
        return isBooked;
    }

    public String getSeatNumber() {
        return seatNumber;
    }

    public void displaySeatStatus() {
        System.out.println("Seat : " + seatNumber + " | Booked : " + isBooked);
    }
}