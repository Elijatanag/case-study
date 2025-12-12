import java.util.Scanner;

class Passenger {
    private String name;
    private double distance;

    public String getName() {
        return name;
    }

    public void setName(String n) {
        this.name = n;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double d) {
        this.distance = d;
    }

    public double calculateFare() {
        return distance * 10; // Regular fare
    }
}

class Student extends Passenger {
    @Override
    public double calculateFare() {
        return getDistance() * 8; // Student discount
    }
}

class SeniorCitizen extends Passenger {
    @Override
    public double calculateFare() {
        return getDistance() * 7; // Senior discount
    }
}

public class TransportFareSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== PUBLIC TRANSPORT FARE SYSTEM ===");
            System.out.println("1. Regular Passenger");
            System.out.println("2. Student Passenger");
            System.out.println("3. Senior Citizen Passenger");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            if (choice == 1) {
                Passenger p = new Passenger();
                processPassenger(sc, p);
            } else if (choice == 2) {
                Student s = new Student();
                processPassenger(sc, s);
            } else if (choice == 3) {
                SeniorCitizen scit = new SeniorCitizen();
                processPassenger(sc, scit);
            } else if (choice == 4) {
                System.out.println("Thank you for using the system!");
            } else {
                System.out.println("Invalid choice!");
            }

        } while (choice != 4);
    }

    static void processPassenger(Scanner sc, Passenger p) {

        System.out.print("Enter Passenger Name: ");
        p.setName(sc.nextLine());

        System.out.print("Enter Distance (km): ");
        p.setDistance(sc.nextDouble());

        double fare = p.calculateFare();

        System.out.println("\n--- FARE DETAILS ---");
        System.out.println("Name: " + p.getName());
        System.out.println("Distance: " + p.getDistance() + " km");
        System.out.println("Total Fare: ₱" + fare);
    }
}
