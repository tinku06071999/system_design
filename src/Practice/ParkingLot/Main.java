package Practice.ParkingLot;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to Parking Lot System");
        System.out.println("Please select the option from below");
        Entry entry;
        boolean continueLoop = true;
        while (continueLoop) {
            System.out.println("1. Entry");
            System.out.println("2. Exit");
            System.out.println("3. Payment");
            System.out.println("4. Exit the system");
            Scanner sc = new Scanner(System.in);
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Enter the vehicle Type");
                    System.out.println("Example: Car, Bike, Truck");
                    String vehicleType = sc.next();
                    System.out.println("Enter the vehicle Number");
                    String vehicleNumber = sc.next();
                    if(vehicleType.equals("Bike") || vehicleType.equals("Car") || vehicleType.equals("Truc")){
                        System.out.println("Valid vehicle type");
                        entry = new Entry(vehicleType, vehicleNumber);
                        entry.park();
                        break;
                    } else {
                        System.out.println("Invalid vehicle type");
                        break;
                    }
                case 2:
                    System.out.println("Exit");
                    break;
                case 3:
                    System.out.println("Payment");
                    break;
                case 4:
                    System.out.println("Exiting the system");
                    continueLoop = false;
                    break;
                default:
                    System.out.println("Invalid option");
                    break;
            }
        }
    }
}
