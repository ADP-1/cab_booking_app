import java.util.*;

public class RideBookingSystem {

    private List<Ride> rideList = new ArrayList<>();

    public void addRide(Ride ride) {
        rideList.add(ride);
    }

    public List<Ride> getAllRides() {
        return rideList;
    }

    public List<Ride> searchRide(String source, String destination) {
        List<Ride> result = new ArrayList<>();

        for (Ride r : rideList) {
            if (r.source.equalsIgnoreCase(source)
                    && r.destination.equalsIgnoreCase(destination)
                    && r.availableSeats > 0) {
                result.add(r);
            }
        }
        return result;
    }

    public boolean bookRide(Ride ride, int seats) {
        return ride.bookSeat(seats);
    }
}
