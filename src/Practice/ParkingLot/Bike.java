package Practice.ParkingLot;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Bike implements Vehicle {
    private final String vehicleType = "BIKE";
    private String vehicleNumber;

    public Bike(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
    }

    @Override
    public String getVehicleType() {
        return vehicleType;
    }

    @Override
    public String getVehicleNumber() {
        return vehicleNumber;
    }
}
