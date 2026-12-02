package Practice.ParkingLot;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class ParkingLot {
    private String parkingSpot;
    private Vehicle vehicle;

    private HashMap<String, Bike> bikes = new HashMap<>();
    private HashMap<String, Car> cars = new HashMap<>();
    private HashMap<String, Truc> trucs = new HashMap<>();
    private int[][] bikeSpots = new int[10][10]; // Example size, adjust as needed
    private int[][] carSpots = new int[10][10]; // Example size, adjust as needed
    private int[][] trucSpots = new int[10][10]; // Example size, adjust as needed

    public boolean parkVehicle(String vehicleType, String vehicleNumber) {

        if (vehicleType.equals("Bike")) {
            Bike bikeObj= new Bike(vehicleNumber);
            List<String> bikeList = bikeObj.getVehicles();
            bikeList.add(vehicleNumber);
            int row = bikeSpots.length;
            int col = bikeSpots[0].length;
            int[][] emptySpot = getParkingSpot(bikeSpots, row, col);

            if (emptySpot[0][0] != -1 && emptySpot[0][1] != -1) {
                bikes.put(parkingSpot, bikeObj);
                System.out.printf("Bike with vehicle number %s is parked at %s\n", vehicle.getVehicleNumber(), parkingSpot);
                return true;
            }else{
                System.out.println("No empty spot available for Bike");
                return false;
            }
        } else if (vehicleType.equals("Car")) {
            Car CarObj= new Car(vehicleNumber);
            List<String> carList = CarObj.getVehicles();
            carList.add(vehicleNumber);
            int row = carSpots.length;
            int col = carSpots[0].length;

            int[][] emptySpot = getParkingSpot(carSpots, row, col);
            if (emptySpot[0][0] != -1 && emptySpot[0][1] != -1) {
                Car car = new Car(vehicleNumber);
                cars.put(parkingSpot, car);
                System.out.printf("Car with vehicle number %s is parked at %s\n", vehicle.getVehicleNumber(), parkingSpot);
                return true;
            } else {
                System.out.println("No empty spot available for Car");
                return false;
            }
        } else if (vehicleType.equals("Truc")) {
            Truc TrucObj = new Truc(vehicleNumber);
            List<String> trucList = TrucObj.getVehicles();
            trucList.add(vehicleNumber);
            int row = trucSpots.length;
            int col = trucSpots[0].length;

            int[][] emptySpot = getParkingSpot(trucSpots, row, col);
            if (emptySpot[0][0] != -1 && emptySpot[0][1] != -1) {
                Truc truc = new Truc(vehicleNumber);
                trucs.put(parkingSpot, truc);
                System.out.printf("Truc with vehicle number %s is parked at %s\n", vehicle.getVehicleNumber(), parkingSpot);
                return true;
            } else {
                System.out.println("No empty spot available for Truc");
                return false;
            }
        }
        return false;
    }

    public int[][] getParkingSpot(int[][] spots, int row, int col){
        int [][] emptySpot = new int[1][2];
        Arrays.fill(emptySpot, -1);
        for(int i = 0; i<row; i++){
            for(int j=0; j<col;j++){
                if(spots[i][j] == 0){
                    emptySpot[0][0] = i;
                    emptySpot[0][1] = j;
                    return emptySpot;
                }
            }
        }
        return emptySpot;
    }
}



