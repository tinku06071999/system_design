package Practice.ParkingLot;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Entry {

    private Vehicle vehicle;

    public  Entry(String vehicleType, String vehicleNumber) {
        if (vehicleType.equalsIgnoreCase("Bike")){
            vehicle = new Bike(vehicleNumber);
        }else if(vehicleType.equalsIgnoreCase("Car")){
            vehicle = new Car(vehicleNumber);
        }else if(vehicleType.equalsIgnoreCase("Truck")){
            vehicle = new Truc(vehicleNumber);
        }
    }
    public void park(ParkingLotManager parkingLotManager, ParkingLot parkingLot) {
         String vehicleType = vehicle.getVehicleType();
         String vehicleNumber = vehicle.getVehicleNumber();
         Ticket ticketReceipt = parkingLotManager.parkVehicle(this.vehicle);
         if(ticketReceipt != null){
             System.out.println("vehicle parked check the ticket details above:");
         }else{
             System.out.println("vehicle not parked!");
         }
         return;
    }

}
