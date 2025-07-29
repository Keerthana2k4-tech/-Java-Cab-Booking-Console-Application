import java.util.*;

class User {
    String username;
    String password;

    User(String username, String password) {
        this.username = username;
        this.password = password;
    }
}

class Place {
    String name;
    double latitude;
    double longitude;

    Place(String name, double lat, double lon) {
        this.name = name;
        this.latitude = lat;
        this.longitude = lon;
    }
}

class Driver {
    String name;
    double latitude;
    double longitude;
    double rating;

    Driver(String name, double lat, double lon, double rating) {
        this.name = name;
        this.latitude = lat;
        this.longitude = lon;
        this.rating = rating;
    }
}

public class CabBookingSystem {
    static final double RADIUS = 6371.0;
    static Scanner sc = new Scanner(System.in);
    static ArrayList<User> users = new ArrayList<>();

    static Place[] places = {
        new Place("Annanagar", 13.0850, 80.2101),
        new Place("Nungambakkam", 13.0569, 80.2425),
        new Place("Mogappair", 13.0837, 80.1750),
        new Place("Ambattur", 13.1143, 80.1548),
        new Place("Adyar", 13.0012, 80.2565),
        new Place("Velacherry", 12.9815, 80.2180),
        new Place("Perungalathur", 12.8922, 80.0847),
        new Place("Kalavakkam", 12.7833, 80.2042),
        new Place("Tnagar",13.0405,80.2337),
        new Place("OMR",12.9122 ,80.2279),
        new Place("Marina beach",13.0500 ,80.2824),
        new Place("Puraisaiwakkam",13.0803 ,80.2497),
        new Place("Surapet",13.1356 ,80.1718),
        new Place("Thambaram",12.9242,80.1275),
        new Place("Chrompet",12.9465 ,80.1408),
        new Place("Valluvar kottam",13.0527 ,80.2411),
        new Place("Koyembedu",13.0729 ,80.1943),
        new Place("West mambalam",13.0360 ,80.2247),
        new Place("Mylapore",13.0329 ,80.2700),
        new Place("Central",13.0827 ,80.2750),
        new Place("Egmore",13.0724 ,80.2598),
        new Place("Vadapalani",13.0507 ,80.2125),
        new Place("Chennai Airport",12.9815 ,80.1636),
        new Place("Semozhi poonga",13.0515 ,80.2549),
        new Place("Thiruvaanmaiyur",12.9877 ,80.2607),
        new Place("Mount road",13.0606 ,80.2637),
        new Place("Broad way",13.0949,80.2836),
        new Place("Sowcarpet",13.0964 ,80.2815)
    };

    static ArrayList<Driver> drivers = new ArrayList<>(List.of(
        new Driver("Arun", 13.0850, 80.2101, 4.8),
        new Driver("Naveen", 13.0569, 80.2425, 4.62),
        new Driver("Murugan", 13.0837, 80.1750, 4.88),
        new Driver("Arvind", 13.1143, 80.1548, 4.56),
        new Driver("Ganesha", 13.0012, 80.2565, 5.00),
        new Driver("Vinoth", 12.9815, 80.2180, 4.5),
        new Driver("Praveen", 12.8922, 80.0847, 5.0),
        new Driver("Krishna", 12.7833, 80.2042, 4.2),
        new Driver("Tino",13.0405,80.2337 ,4.79),
        new Driver("Origo",12.9122 ,80.2279 ,4.89),
        new Driver("Mithun",13.0500 ,80.2824,4.66),
        new Driver("Punith",13.0803 ,80.2497 ,4.52),
        new Driver("Suresh",13.1356 ,80.1718 ,4.23),
        new Driver("Thamizh",12.9242,80.1275 ,4.32),
        new Driver("Chandru",12.9465 ,80.1408 ,4.13),
        new Driver("Vallavan",13.0527 ,80.2411 ,4.83),
        new Driver("Keshav",13.0729 ,80.1943 ,5.00),
        new Driver("Widhun",13.0360 ,80.2247 ,5.0),
        new Driver("Myskinn",13.0329 ,80.2700 ,4.32),
        new Driver("Chola",13.0827 ,80.2750 ,4.4),
        new Driver("Enry",13.0724 ,80.2598 ,4.5),
        new Driver("Videsh",13.0507 ,80.2125 ,4.6),
        new Driver("Chiran",12.9815 ,80.1636 ,4.36),
        new Driver("Sethu",13.0515 ,80.2549,4.15),
        new Driver("Thiru",12.9877 ,80.2607 ,4.13),
        new Driver("Monty",13.0606 ,80.2637 ,4.23),
        new Driver("Biskin",13.0949,80.2836 ,4.98),
        new Driver("Sowrav",13.0964 ,80.2815 ,5.00)
    ));

    static boolean validateCoupon(String code) {
        return code.equals("123");
    }

    static double toRadians(double degree) {
        return degree * Math.PI / 180.0;
    }

    static double calculateDistance(double lat1, double lon1, double lat2, double lon2) {
        double dLat = toRadians(lat2 - lat1);
        double dLon = toRadians(lon2 - lon1);
        double a = Math.sin(dLat / 2) * Math.sin(dLat / 2) +
                   Math.cos(toRadians(lat1)) * Math.cos(toRadians(lat2)) *
                   Math.sin(dLon / 2) * Math.sin(dLon / 2);
        double c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
        return RADIUS * c;
    }

    static double calculateCabCost(int cabType, double distance) {
        double baseFare = 0, ratePerKm = 0;
        switch (cabType) {
            case 1: baseFare = 50; ratePerKm = 10; break;
            case 2: baseFare = 100; ratePerKm = 15; break;
            case 3: baseFare = 150; ratePerKm = 20; break;
            default: return -1;
        }
        return baseFare + ratePerKm * distance;
    }

    static int generateOTP() {
        Random rand = new Random();
        return rand.nextInt(9000) + 1000;
    }

    public static void main(String[] args) {
        System.out.println("WELCOME TO OUR CAB BOOKING SYSTEM!!!");

        // Signup
        System.out.print("ENTER USERNAME TO SIGNUP: ");
        String newUsername = sc.nextLine();
        System.out.print("ENTER PASSWORD: ");
        String newPassword = sc.nextLine();
        users.add(new User(newUsername, newPassword));

        // Login
        System.out.println("\nLOGIN OPTIONS:");
        System.out.println("1. LOGIN WITH NORMAL ACCOUNT");
        System.out.println("2. LOGIN WITH GOOGLE");
        System.out.print("CHOOSE AN OPTION: ");
        int loginChoice = Integer.parseInt(sc.nextLine());

        boolean loggedIn = false;

        if (loginChoice == 1) {
            System.out.print("USERNAME: ");
            String uname = sc.nextLine();
            System.out.print("PASSWORD: ");
            String pwd = sc.nextLine();

            loggedIn = users.stream().anyMatch(u -> u.username.equals(uname) && u.password.equals(pwd));
        } else if (loginChoice == 2) {
            System.out.print("ENTER GOOGLE EMAIL: ");
            String email = sc.nextLine();
            if (email.endsWith("@gmail.com")) {
                System.out.println("GOOGLE AUTH SUCCESSFUL FOR " + email);
                loggedIn = true;
                users.add(new User(email, "GOOGLE_USER"));
            } else {
                System.out.println("GOOGLE AUTH FAILED. Use @gmail.com only.");
            }
        }

        if (!loggedIn) {
            System.out.println("LOGIN FAILED.");
            return;
        }

        System.out.println("\nLOGIN SUCCESSFUL!");

        System.out.print("\nENTER PICKUP CITY NAME: ");
String pickupCity = sc.nextLine();
Place pickup = null;

System.out.print("ENTER DROP CITY NAME: ");
String dropCity = sc.nextLine();
Place drop = null;

for (Place p : places) {
    if (p.name.equalsIgnoreCase(pickupCity)) {
        pickup = p;
    }
    if (p.name.equalsIgnoreCase(dropCity)) {
        drop = p;
    }
}

if (pickup == null || drop == null) {
    System.out.println("INVALID CITY NAMES ENTERED.");
    return;
}

double distance = calculateDistance(pickup.latitude, pickup.longitude, drop.latitude, drop.longitude);
System.out.printf("DISTANCE BETWEEN %s AND %s IS: %.2f KM\n", pickup.name, drop.name, distance);

System.out.println("\nCAB TYPES:\n1. MINI (up to 4)");
System.out.println("2. SEDAN (up to 6)");
System.out.println("3. SUV (up to 8)");
System.out.print("CHOOSE CAB TYPE: ");
int cabType = Integer.parseInt(sc.nextLine());

double cost = calculateCabCost(cabType, distance);
if (cost < 0) {
    System.out.println("INVALID CAB TYPE");
    return;
}

// Peak hour charges
Calendar now = Calendar.getInstance(TimeZone.getTimeZone("Asia/Kolkata"));
int hour = now.get(Calendar.HOUR_OF_DAY);
int extraCharge = (hour >= 7 && hour <= 21) ? 100 : 0;
if (extraCharge > 0) {
    System.out.println("PEAK TIME CHARGE APPLIED: ₹100");
}

cost += extraCharge;
System.out.printf("CAB COST (INCLUDING PEAK CHARGES): ₹%.2f\n", cost);

// Advanced booking
System.out.println("\nADVANCE BOOKING OPTIONS:");
System.out.println("1. No Advance Booking");
System.out.println("2. 1-Day Advance (+₹150)");
System.out.println("3. 2-Day Advance (+₹300)");
System.out.println("4. 3-Day Advance (+₹400)");
System.out.print("YOUR CHOICE: ");
int adv = Integer.parseInt(sc.nextLine());

double advCharges = switch (adv) {
    case 2 -> 150;
    case 3 -> 300;
    case 4 -> 400;
    default -> 0;
};

cost += advCharges;
System.out.printf("\nTOTAL FARE BEFORE DISCOUNT: ₹%.2f\n", cost);

// Coupon Code
System.out.print("\nDO YOU HAVE A COUPON CODE? (yes/no): ");
String hasCoupon = sc.nextLine();
if (hasCoupon.equalsIgnoreCase("yes")) {
    System.out.print("ENTER COUPON CODE: ");
    String code = sc.nextLine();
    if (validateCoupon(code)) {
        System.out.println("COUPON VALID. ₹50 DISCOUNT APPLIED.");
        cost -= 50;
    } else {
        System.out.println("INVALID COUPON CODE.");
    }
}

System.out.printf("\nFINAL TOTAL: ₹%.2f\n", cost);

// Confirm or cancel
System.out.print("\nCONFIRM BOOKING? (yes/no): ");
String confirm = sc.nextLine();
if (confirm.equalsIgnoreCase("no")) {
    double cancelFee = cost * 0.07;
    System.out.printf("BOOKING CANCELLED. CANCELLATION FEE: ₹%.2f\n", cancelFee);
    return;
}

// Assign driver
Driver assigned = null;
for (Driver d : drivers) {
    if (d.latitude == pickup.latitude && d.longitude == pickup.longitude) {
        assigned = d;
        break;
    }
}

if (assigned != null) {
    System.out.printf("\nDRIVER ASSIGNED: %s (RATING: %.1f)\n", assigned.name, assigned.rating);
} else {
    System.out.println("NO DRIVER FOUND NEARBY, ASSIGNING RANDOM DRIVER...");
    assigned = drivers.get(new Random().nextInt(drivers.size()));
    System.out.printf("DRIVER ASSIGNED: %s (RATING: %.1f)\n", assigned.name, assigned.rating);
}

// OTP
int otp = generateOTP();
System.out.printf("\nSHARE THIS OTP WITH DRIVER: %d\n", otp);

// Rating after ride
System.out.print("\nENTER DRIVER RATING [1-5]: ");
double newRating = Double.parseDouble(sc.nextLine());
assigned.rating = newRating;
System.out.println("THANK YOU FOR YOUR FEEDBACK! RIDE COMPLETED.");
    }
}
