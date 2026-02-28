package spot;

import vehicle.Vehicle;

public class ParkingSpot {

    private final int id;
    private final int floorNo;
    private boolean isFree = true;
    private Vehicle vehicle;

    public ParkingSpot(int id, int floorNo) {
        this.id = id;
        this.floorNo = floorNo;
    }

    public void park(Vehicle vehicle) {
        this.vehicle = vehicle;
        this.isFree = false;
    }

    public void unpark() {
        this.vehicle = null;
        this.isFree = true;
    }

    public boolean isFree()      { return isFree; }
    public int getId()           { return id; }
    public int getFloorNo()      { return floorNo; }
    public Vehicle getVehicle()  { return vehicle; }

    @Override
    public String toString() {
        return "Spot[floor=" + floorNo + ", id=" + id + ", free=" + isFree + "]";
    }
}
