package Practice.ParkingLot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Bike implements Vehicle {
    private final String vehicleType = "Bike";
    private String vehicleNumber;
    private List<String> listOfBikes = new ArrayList<>();

    public Bike(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
        listOfBikes.add(vehicleNumber);
    }

    @Override
    public String getVehicleType() {
        return vehicleType;
    }

    @Override
    public String getVehicleNumber() {
        return vehicleNumber;
    }
    @Override
    public List<String> getVehicles() {
        return listOfBikes;
    }
}
