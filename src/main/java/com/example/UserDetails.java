package com.example;
import com.example.User;
class UserDetails extends User {
    public UserDetails(int userId, String name, String email) {
        super(userId, name, email);
    }

    public void displayUserDetails() {
        System.out.println("USER ID: " + userId);
        System.out.println("USER NAME: " + name);
        System.out.println("USER EMAIL: " + email);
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

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        if (isValidEmail(email)) {
            this.email = email;
        } else {
            System.out.println("Invalid Email");
        }
    }

    public void performRole() {
        System.out.println("user role");
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@");
    }
}

    