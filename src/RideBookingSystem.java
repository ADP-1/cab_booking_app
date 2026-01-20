import java.util.ArrayList;
import java.util.List;

public class RideBookingSystem {
    public List<Ride> rideList = new ArrayList<Ride>();

    registerUser(){

    }

    login(){

    }

    public void createRide(String source, String destination, int total_seats, int available_seats, double fare){
        Ride ride = new Ride(source, destination, total_seats, available_seats, fare);
        rideList.add(ride);
    }

    public List<Ride> getAllRide() {
        return rideList;
    }

    searchRide(){

    }

    bookRide(){

    }
}
