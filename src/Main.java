import java.util.*;

public class Main {

    public static void main(String[] args) {

        User u1 = new User("Aditya", "adi@mail.com", 9876543210L);
        User u2 = new User("Rahul", "rahul@mail.com", 9123456789L);

        RideBookingSystem system = new RideBookingSystem();

        system.addRide(new Ride("Delhi", "Gurgaon", 5, 3, 700, u1));
        system.addRide(new Ride("Jaipur", "Jaisalmer", 7, 6, 300, u2));
        system.addRide(new Ride("Meerut", "Noida", 5, 1, 600, u1));
        system.addRide(new Ride("Delhi", "Dehradun", 7, 4, 800, u2));

        System.out.println("All rides:");
        for (Ride r : system.getAllRides()) {
            System.out.println(r);
        }

        System.out.println("\nSearching Delhi → Gurgaon");
        List<Ride> found = system.searchRide("Delhi", "Gurgaon");

        if (!found.isEmpty()) {
            Ride selected = found.get(0);
            boolean booked = system.bookRide(selected, 2);
            System.out.println("Booking 2 seats: " + (booked ? "Success" : "Failed"));
            System.out.println("Updated Ride: " + selected);
        }
    }
}
