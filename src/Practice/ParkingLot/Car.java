package Practice.ParkingLot;

import java.util.ArrayList;
import java.util.List;

public class Car implements Vehicle{
    private final String vehicleType = "Car";
    private String vehicleNumber;
    private List<String> listOfCars = new ArrayList<>();

    public Car(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
        listOfCars.add(vehicleNumber);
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
        return listOfCars;
    }
}
