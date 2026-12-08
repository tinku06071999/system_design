package Practice.ParkingLot;

import java.util.HashMap;

public class ParkingLotManager {
    // map is <TicketId, vehicleObj>
    private HashMap<String, Bike> bikes = new HashMap<>();
    private HashMap<String, Car> cars = new HashMap<>();
    private HashMap<String, Truc> trucs = new HashMap<>();

    private final ParkingLot parkingLot;
    private final TicketManager ticketManager;

    public ParkingLotManager(ParkingLot parkingLot, TicketManager ticketManager) {
        this.parkingLot = parkingLot;
        this.ticketManager = ticketManager;
    }

    public Ticket parkVehicle(Vehicle vehicle) {
        int[] emptySpots;
        String vehicleType = vehicle.getVehicleType();
        Ticket ticketReceipt;
        if (vehicleType.equalsIgnoreCase("BIKE")) {
            Bike bikeObj = new Bike(vehicle.getVehicleNumber());
            emptySpots = parkingLot.parkVehicle(vehicle);
            if (emptySpots[0] != -1 && emptySpots[1] != -1) {
                ticketReceipt = ticketManager.issueTicekt(vehicle, emptySpots);
                String ticketId = ticketReceipt.getTicketId();
                bikes.put(ticketId, bikeObj);
                return ticketReceipt;
            } else {
                System.out.println(vehicleType + " parking lot is full");
                return null;
            }
        } else if (vehicleType.equalsIgnoreCase("CAR")) {
            Car carObj = new Car(vehicle.getVehicleNumber());
            emptySpots = parkingLot.parkVehicle(vehicle);
            if (emptySpots[0] != -1 && emptySpots[1] != -1) {
                ticketReceipt = ticketManager.issueTicekt(vehicle, emptySpots);
                String ticketId = ticketReceipt.getTicketId();
                cars.put(ticketId, carObj);
                return ticketReceipt;

            } else {
                System.out.println(vehicleType + " parking lot is full");
                return null;
            }
        } else if (vehicleType.equalsIgnoreCase("TRUCK")) {
            Truc truckObj = new Truc(vehicle.getVehicleNumber());
            emptySpots = parkingLot.parkVehicle(vehicle);
            if (emptySpots[0] != -1 && emptySpots[1] != -1) {
                ticketReceipt = ticketManager.issueTicekt(vehicle, emptySpots);
                String ticketId = ticketReceipt.getTicketId();
                trucs.put(ticketId, truckObj);
                return ticketReceipt;

            } else {
                System.out.println(vehicleType + " parking lot is full");
                return null;
            }
        } else {
            System.out.println("Not a valid vehicle type!");
        }
        return  null;
    }
    public void removeVehicle(Ticket ticket){
        String vehicleType = ticket.getVehicleType();
        String tickedId = ticket.getTicketId();
        boolean isRemoved = parkingLot.removeVehicle(ticket);
        if (isRemoved){
            if (vehicleType.equalsIgnoreCase("BIKE")){
                bikes.remove(tickedId);
            }else if (vehicleType.equalsIgnoreCase("CAR")){
                cars.remove(tickedId);
            }else if (vehicleType.equalsIgnoreCase("TRUCK")){
                trucs.remove(tickedId);
            }
            ticketManager.removeTicket(tickedId);
        }else{
            System.out.println("Not a valid vehicle type");
        }
    }
    public int[][] getParkedSpots(String vehicleType){
        return parkingLot.getParkedVehiclesSpots(vehicleType);
    }

}

