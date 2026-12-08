package Practice.ParkingLot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ParkingLot {

    private int[][] bikeSpots = new int[10][10]; // Example size, adjust as needed
    private int[][] carSpots = new int[10][10]; // Example size, adjust as needed
    private int[][] trucSpots = new int[10][10];

    public int [] parkVehicle(Vehicle vehicle) {
        String vehicleType = vehicle.getVehicleType();
        if(vehicleType.equalsIgnoreCase("BIKE")){
            int[] emptySpots = getParkingSpot(bikeSpots);
            if (emptySpots[0] != -1 && emptySpots[1] != -1){
                bikeSpots[emptySpots[0]][emptySpots[1]] = 1;
            }
            return emptySpots;

        }else if (vehicleType.equalsIgnoreCase("CAR")){
            int[] emptySpots = getParkingSpot(carSpots);
            if (emptySpots[0] != -1 && emptySpots[1] != -1){
                carSpots[emptySpots[0]][emptySpots[1]] = 1;
            }
            return emptySpots;

        }else if(vehicleType.equalsIgnoreCase("TRUCK")){
            int[] emptySpots = getParkingSpot(trucSpots);
            if (emptySpots[0] != -1 && emptySpots[1] != -1){
                trucSpots[emptySpots[0]][emptySpots[1]] = 1;
            }
            return emptySpots;

        }else{
            System.out.println("Not a valid vehicle type!");

        }
         return new int [] {-1,-1};
    }

    public int[][] getParkedVehiclesSpots(String vehicleType) {
        if(vehicleType.equalsIgnoreCase("Bike")) {
            return bikeSpots;
        }else if(vehicleType.equalsIgnoreCase("Car")) {
            return carSpots;
        }else if(vehicleType.equalsIgnoreCase("Truck")) {
            return trucSpots;
        }
                return new int[][]{new int[]{-1}};
    }

    public boolean removeVehicle(Ticket ticketReciept){
        int [] parkingSpot = ticketReciept.getParkingSpot();
        String vehicleType = ticketReciept.getVehicleType();
        if(vehicleType.equalsIgnoreCase("BIKE")){
            bikeSpots[parkingSpot[0]][parkingSpot[1]] = 0;
            return true;
        }else if(vehicleType.equalsIgnoreCase("CAR")){
            carSpots[parkingSpot[0]][parkingSpot[1]] = 0;
            return true;

        }else if (vehicleType.equalsIgnoreCase("TRUCK")){
            trucSpots[parkingSpot[0]][parkingSpot[1]] = 0;
            return true;
        }
        return false;
    }

    public int[] getParkingSpot(int[][] spots) {
        int row = spots.length;
        int col = spots[0].length;

        int[] emptySpot = new int[2];
        Arrays.fill(emptySpot, -1);

        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {

                if (spots[i][j] == 0) {
                    emptySpot[0] = i;
                    emptySpot[1] = j;
                    return emptySpot;
                }
            }
        }
        return emptySpot;
    }
}







