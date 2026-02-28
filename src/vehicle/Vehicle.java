package vehicle;

public abstract class Vehicle {

    protected String plateNumber;

    public Vehicle(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public abstract String getVehicleType();

    @Override
    public String toString() {
        return getVehicleType() + " [" + plateNumber + "]";
    }
}
