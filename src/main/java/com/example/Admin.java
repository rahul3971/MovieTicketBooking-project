package com.example;

public class Admin extends User {
    public Admin(int userId, String name, String email) {
        super(userId, name, email);
    }

    public void addMovie() {
        System.out.println("Movie added successfully!");
    }

    @Override
    public void performRole() {
        System.out.println("Admin managing system");
    }
}

