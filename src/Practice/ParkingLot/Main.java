package Practice.ParkingLot;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ParkingLot parkingLot = new ParkingLot();
        TicketManager ticketManager = new TicketManager();
        ParkingLotManager parkingLotManager = new ParkingLotManager(parkingLot, ticketManager);
        System.out.println("Welcome to Parking Lot System");
        System.out.println("Please select the option from below");
        Entry entry;
        boolean continueLoop = true;
        while (continueLoop) {
            System.out.println("1. Entry");
            System.out.println("2. Exit");
            System.out.println("3. Get the list of vehicles parked in the parking lot");
            System.out.println("4.Get list of tickets");
            System.out.println("5. Exit the system");
            Scanner sc = new Scanner(System.in);
            int option = sc.nextInt();
            switch (option) {
                case 1:
                    System.out.println("Enter the vehicle Type");
                    System.out.println("Example: Car, Bike, Truck");
                    String vehicleType = sc.next();
                    System.out.println("Enter the vehicle Number");
                    String vehicleNumber = sc.next();
                    if(vehicleType.equalsIgnoreCase("BIKE") || vehicleType.equalsIgnoreCase("CAR") || vehicleType.equalsIgnoreCase("TRUCK")){
//                       System.out.println("Valid vehicle type");
                        entry = new Entry(vehicleType, vehicleNumber);
                        entry.park(parkingLotManager, parkingLot);
                        break;
                    } else {
                        System.out.println("Invalid vehicle type");
                        break;
                    }
                case 2:
                    Exit exit = new Exit();
                    System.out.println("Enter the ticket ID for exit");
                    String ticketId = sc.next();
                    exit.exitVehicle(parkingLotManager, ticketManager, ticketId);
                    break;
                case 3:
                    System.out.println("Enter the vehicle type for which you want to see the list of parked vehicles:");
                    vehicleType = sc.next();
                    vehicleType = vehicleType;
                    int[][] parkedSpots = parkingLotManager.getParkedSpots(vehicleType);
//                    System.out.println(parkedSpots[0][0] + " " + parkedSpots[0][1]);
                    if (parkedSpots[0][0] == 0) {
                        System.out.println("No " + vehicleType + " vehicles are currently parked in the parking lot.");
                    } else {
                        System.out.println("List of " + vehicleType + " vehicles currently parked in the parking lot:");
                        for (int i = 0;i<parkedSpots.length; i++) {
                            for(int j = 0; j<parkedSpots[0].length;j++){
                                if (parkedSpots[i][j] == 1){
                                    System.out.println("R"+i+"C"+j);
                                }
                            }
                        }
                    }
                    break;
                case 4:
                    System.out.println("Enter the vehicle type to get the list");
                     vehicleType = sc.next();
                    List<Ticket> activeTickets = ticketManager.getTicketList(vehicleType);
                    if(activeTickets.size() != 0) {
                        System.out.println(activeTickets);
                    }else{
                        System.out.println("zero tickets generated yet for this vehicle type");
                    }
                    break;
                case 5:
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
