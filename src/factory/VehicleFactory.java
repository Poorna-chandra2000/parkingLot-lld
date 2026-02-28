package factory;

import vehicle.Bike;
import vehicle.Car;
import vehicle.Vehicle;

public class VehicleFactory {

    private VehicleFactory() {}

    public static Vehicle getVehicle(String type, String plateNumber) {
        switch (type.toLowerCase()) {
            case "car":  return new Car(plateNumber);
            case "bike": return new Bike(plateNumber);
            default:     throw new IllegalArgumentException("Unknown vehicle type: " + type);
        }
    }
}
