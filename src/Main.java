import java.util.*;
public class Main {
    static Scanner sc = new Scanner(System.in);
    static RideBookingSystem system = new RideBookingSystem();
    static Map<String, User> users = new HashMap<>();
    static String[] CITIES = {"Delhi", "Gurgaon", "Noida", "Meerut", "Dehradun", "Jaipur", "Jaisalmer"};
    static Map<Integer, String> cityMap = new HashMap<>();


    public static void main(String[] args) {
        for (int i = 0; i < CITIES.length; i++) cityMap.put(i + 1, CITIES[i]);
        seedData();
        while (true) {
            System.out.println("1. Register User\n2. Add Ride\n3. Search Ride\n4. Book Ride\n5. View All\n6. Exit");
            int ch = sc.nextInt(); sc.nextLine();
            switch (ch) {
                case 1 -> registerUser();
                case 2 -> addRide();
                case 3 -> searchRide();
                case 4 -> bookRide();
                case 5 -> showAllRides();
                case 6 -> { return; }
            }
        }
    }


    static void seedData() {
        User u1 = new User("Aditya", "adi@mail.com", 9999);
        User u2 = new User("Rahul", "rahul@mail.com", 8888);
        users.put(u1.email, u1); users.put(u2.email, u2);
        system.addRide(new Ride("Delhi","Gurgaon",5,3,700,u1));
        system.addRide(new Ride("Delhi","Dehradun",7,4,800,u2));
    }


    static String chooseCity(String label) {
        System.out.println("Select " + label);
        for (int i = 1; i <= CITIES.length; i++) System.out.println(i + ". " + cityMap.get(i));
        int c = sc.nextInt(); sc.nextLine();
        return cityMap.get(c);
    }


    static void registerUser() {
        System.out.print("Name: "); String n = sc.nextLine();
        System.out.print("Email: "); String e = sc.nextLine();
        System.out.print("Mobile: "); long m = sc.nextLong(); sc.nextLine();
        users.put(e, new User(n,e,m));
    }


    static void addRide() {
        System.out.print("Owner email: "); String e = sc.nextLine();
        User u = users.get(e); if (u == null) return;
        String src = chooseCity("Source"); String dst = chooseCity("Destination");
        System.out.print("Seats: "); int s = sc.nextInt();
        System.out.print("Fare: "); double f = sc.nextDouble(); sc.nextLine();
        system.addRide(new Ride(src,dst,s,s,f,u));
    }


    static void searchRide() {
        String src = chooseCity("Source");
        String dst = chooseCity("Destination");

        List<Ride> results = system.searchRide(src, dst);

        if (results.isEmpty()) {
            System.out.println("\nNo rides available for " + src + " → " + dst);
            return;
        }

        System.out.println("\nAvailable rides for " + src + " → " + dst + ":");
        for (int i = 0; i < results.size(); i++) {
            System.out.println((i + 1) + ". " + results.get(i));
        }
    }


    static void bookRide() {
        String src = chooseCity("Source"); String dst = chooseCity("Destination");
        List<Ride> r = system.searchRide(src,dst);
        if (r.isEmpty()) return;
        for (int i=0;i<r.size();i++) System.out.println((i+1)+". "+r.get(i));
        int i = sc.nextInt()-1; System.out.print("Seats: "); int s = sc.nextInt(); sc.nextLine();
        system.bookRide(r.get(i),s);
    }


    static void showAllRides() { for (Ride r: system.getAllRides()) System.out.println(r); }
}