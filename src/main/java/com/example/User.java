package com.example;

public class User {
    protected int userId;
    protected String name;
    protected String email;

    public User(int userId, String name, String email) {
        this.userId = userId;
        this.name = name;

        if (isValidEmail(email)) {
            this.email = email;
        } else {
            this.email = "default@gmail.com";
            System.out.println("Wrong email entered, Try again!");
        }
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public void performRole() {
        System.out.println("Performing user role");
    }

    private boolean isValidEmail(String email) {
        return (email != null && email.contains("@"));
    }
}
