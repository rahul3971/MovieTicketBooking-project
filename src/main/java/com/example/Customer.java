package com.example;

public class Customer extends User {
    public Customer(int userId, String name, String email) {
        super(userId, name, email);
    }

    public void bookTicket() {
        System.out.println("Ticket booked successfully!");
    }

    @Override
    public void performRole() {
        System.out.println("Customer booking tickets");
    }
}
