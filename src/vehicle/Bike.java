package vehicle;

public class Bike extends Vehicle {

    public Bike(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public String getVehicleType() {
        return "bike";
    }
}
