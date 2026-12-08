package Practice.ParkingLot;

import java.util.ArrayList;
import java.util.List;

public class Car implements Vehicle{
    private final String vehicleType = "CAR";
    private String vehicleNumber;

    public Car(String vehicleNumber) {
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
