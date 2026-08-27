package com.example;
import com.example.*;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Admin admin = new Admin(1, "Admin", "admin@gmail.com");
        admin.addMovie();

        Theater t1 = new Theater("T1", "PVR", "Chennai");
        Movie m1 = new Movie("M1", "Leo", 150, "Tamil");
        t1.addMovie(m1);

        Show show1 = new Show("S1", m1, t1);

        BookingService bookingService = new BookingService();

        while (true) {
            System.out.println("\n===== MOVIE TICKET BOOKING SYSTEM =====");
            System.out.println("1. View Movie");
            System.out.println("2. Book Ticket");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    try {
                    System.out.println("\nMovie Details:");
                    m1.displayMovieDetails();
                    }catch (Exception e) {
                        System.out.println("Error displaying movie details: " + e.getMessage());
                    }
                    System.out.println("\nAvailable Seats:");
                    show1.displayAvailableSeats();
                    break;

                case 2:
                    System.out.print("Enter your name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter email: ");
                    String email = sc.nextLine();

                    User customer = new Customer(2, name, email);

                    System.out.println("\nAvailable Seats:");
                    show1.displayAvailableSeats();

                    System.out.print("Enter seat number (A1-A5): ");
                    String seatNo = sc.nextLine();

                    Booking booking = bookingService.createBooking(customer, show1, seatNo);

                    if (booking != null) {
                        booking.confirmBooking();
                    }
                    break;

                case 3:
                    System.out.println("Thank you for using the system!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}
