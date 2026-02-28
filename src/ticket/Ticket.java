package ticket;

import spot.ParkingSpot;
import vehicle.Vehicle;

public class Ticket {

    private final String ticketId;
    private final long entryTime;
    private final Vehicle vehicle;
    private final ParkingSpot spot;

    public Ticket(Vehicle vehicle, ParkingSpot spot) {
        this.vehicle   = vehicle;
        this.spot      = spot;
        this.entryTime = System.currentTimeMillis();
        this.ticketId  = vehicle.getVehicleType().toUpperCase() + "-" + vehicle.getPlateNumber() + "-" + entryTime;
    }

    public long getEntryTime()       { return entryTime; }
    public Vehicle getVehicle()      { return vehicle; }
    public ParkingSpot getSpot()     { return spot; }
    public String getTicketId()      { return ticketId; }
    public String getPlateNumber()   { return vehicle.getPlateNumber(); }
    public int getSlotNumber()       { return spot.getId(); }
    public int getFloorNumber()      { return spot.getFloorNo(); }

    @Override
    public String toString() {
        return String.format("Ticket[id=%s | plate=%s | type=%s | floor=%d | slot=%d]",
            ticketId, vehicle.getPlateNumber(), vehicle.getVehicleType(),
            spot.getFloorNo(), spot.getId());
    }
}
