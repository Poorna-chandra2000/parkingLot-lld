package floor;

import spot.ParkingSpot;
import java.util.ArrayList;
import java.util.List;

public class Floor {

    private final int floorNo;
    private final List<ParkingSpot> spots = new ArrayList<>();

    public Floor(int floorNo, int spotCount) {
        this.floorNo = floorNo;
        for (int i = 1; i <= spotCount; i++) {
            spots.add(new ParkingSpot(i, floorNo));
        }
    }

    public ParkingSpot getFreeSpot() {
        for (ParkingSpot spot : spots) {
            if (spot.isFree()) return spot;
        }
        return null;
    }

    public int getFloorNo()              { return floorNo; }
    public List<ParkingSpot> getSpots()  { return spots; }

    public long getAvailableCount() {
        return spots.stream().filter(ParkingSpot::isFree).count();
    }
}
