package Practice.ParkingLot;

public class Entry {
    private String vehicleType;
    private String vehicleNumber;

    private ParkingLot parkingLot;


    public  Entry(String vehicleType, String vehicleNumber) {
        this.vehicleType = vehicleType;
        this.vehicleNumber = vehicleNumber;
    }
    public void park() {
        boolean isParked = parkingLot.parkVehicle(vehicleType, vehicleNumber);
        if (isParked) {
            System.out.println("Vehicle parked successfully.");
        } else {
            System.out.println("Failed to park the vehicle.");
        }
    }


}
