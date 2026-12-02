package Practice.ParkingLot;

import java.util.List;

public interface Vehicle {
     String vehicleType = "";
     String vehicleNumber = "";
     List<List<String>> listOfVehicles = null;
     List<String> getVehicles();
     public String getVehicleType();
     public String getVehicleNumber();

}

