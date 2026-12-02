package Practice.ParkingLot;

import java.util.ArrayList;
import java.util.List;

public class Truc implements Vehicle{
    private final String vehicleType = "Truc";
    private String vehicleNumber;
    List<String> listOfTrucs = new ArrayList<>();

    public Truc(String vehicleNumber) {
        this.vehicleNumber = vehicleNumber;
        listOfTrucs.add(vehicleNumber);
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
        return listOfTrucs;
    }

}
