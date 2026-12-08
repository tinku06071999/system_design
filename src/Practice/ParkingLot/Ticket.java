package Practice.ParkingLot;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;

public class Ticket {
    private String ticketId;
    private String entryTime;
    private String vehicleType;
    private String vehicleNumber;
    private int[] parkingSpot;
    private Vehicle vehicle;

    public  Ticket(String ticketId) {
        this.ticketId = ticketId;
    }

    public Ticket(String ticketId, String entryTime, String vehicleType, String vehicleNumber, int[] parkingSpot) {
        this.ticketId = ticketId;
        this.entryTime = entryTime;
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
        this.parkingSpot = parkingSpot;
    }

    public String getTicketId() {
        return ticketId;
    }

    public String getVehicleNumber() {
        return vehicleNumber;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public int[] getParkingSpot() {
        return parkingSpot;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }
    public String getEntryTime(){
        return  entryTime;
    }

}
