import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args){
        List<Ride> rideList = new ArrayList<>();
        Ride ride1 = new Ride("delhi","Gudgaon",5,3,700.00);
        Ride ride2 = new Ride("Jaipur","Jaiselmer",7,6,300.00);
        Ride ride3 = new Ride("Meerut","Noida",5,1,600.00);
        Ride ride4 = new Ride("Delhi","Dehradun",7,4,800.00);
        rideList.add(ride1);
        rideList.add(ride2);
        rideList.add(ride3);
        rideList.add(ride4);
        System.out.println(rideList);

        RideBookingSystem rideBookingSystem = new RideBookingSystem();
        rideBookingSystem.createRide("delhi","Gudgaon",5,3,700.00);
        System.out.println(rideBookingSystem.getAllRide());
    }
}
