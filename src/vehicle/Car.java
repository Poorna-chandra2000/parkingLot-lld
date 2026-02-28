package vehicle;

public class Car extends Vehicle {

    public Car(String plateNumber) {
        super(plateNumber);
    }

    @Override
    public String getVehicleType() {
        return "car";
    }
}
