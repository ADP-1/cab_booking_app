import java.util.*;

public class Ride {

    String source;
    String destination;
    int totalSeats;
    int availableSeats;
    double fare;
    User createdBy;

    public Ride(String source, String destination, int totalSeats, int availableSeats, double fare, User createdBy) {
        this.source = source;
        this.destination = destination;
        this.totalSeats = totalSeats;
        this.availableSeats = availableSeats;
        this.fare = fare;
        this.createdBy = createdBy;
    }

    public boolean bookSeat(int seats) {
        if (seats <= availableSeats) {
            availableSeats -= seats;
            return true;
        }
        return false;
    }

    @Override
    public String toString() {
        return source + " → " + destination +
                " | Seats: " + availableSeats + "/" + totalSeats +
                " | ₹" + fare;
    }
}
