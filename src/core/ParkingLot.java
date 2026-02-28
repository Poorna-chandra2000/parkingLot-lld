package core;

import factory.PaymentFactory;
import floor.Floor;
import payment.Payment;
import spot.ParkingSpot;
import ticket.Ticket;
import vehicle.Vehicle;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

public class ParkingLot {

    private static volatile ParkingLot instance;
    private final List<Floor> floors = new ArrayList<>();
    private final ConcurrentHashMap<String, Ticket> activeTickets = new ConcurrentHashMap<>();

    private ParkingLot() {}

    public static ParkingLot getInstance() {
        if (instance == null) {
            synchronized (ParkingLot.class) {
                if (instance == null) {
                    instance = new ParkingLot();
                }
            }
        }
        return instance;
    }

    public synchronized void addFloor(int floorNo, int spotCount) {
        floors.add(new Floor(floorNo, spotCount));
        System.out.println("[ParkingLot] Floor " + floorNo + " added with " + spotCount + " spots.");
    }

    public synchronized Ticket parkVehicle(Vehicle vehicle) {
        for (Floor floor : floors) {
            ParkingSpot spot = floor.getFreeSpot();
            if (spot != null) {
                spot.park(vehicle);
                Ticket ticket = new Ticket(vehicle, spot);
                activeTickets.put(ticket.getTicketId(), ticket);
                return ticket;
            }
        }
        return null;
    }

    public synchronized double exitVehicle(Ticket ticket, String paymentMode) {
        ParkingSpot spot = ticket.getSpot();
        spot.unpark();
        activeTickets.remove(ticket.getTicketId());

        long duration = System.currentTimeMillis() - ticket.getEntryTime();
        Payment payment = PaymentFactory.getPaymentByMode(ticket.getVehicle().getVehicleType(), paymentMode);
        double fee = payment.pay(duration);

        System.out.println("[EXIT]  " + ticket + " | Duration: " + duration + "ms | Fee: Rs." + fee);
        return fee;
    }

    public synchronized double exitVehicle(Ticket ticket) {
        return exitVehicle(ticket, "cash");
    }

    public synchronized void printAvailability() {
        System.out.println("\n--- Real-Time Availability ---");
        for (Floor floor : floors) {
            System.out.println("  Floor " + floor.getFloorNo() + " -> " + floor.getAvailableCount() + " spots free");
        }
        System.out.println("------------------------------\n");
    }
}
