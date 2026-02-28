import core.ParkingLot;
import ticket.Ticket;
import vehicle.Vehicle;
import vehicle.Car;
import vehicle.Bike;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException {

        ParkingLot parkingLot = ParkingLot.getInstance();
        parkingLot.addFloor(0, 5);
        parkingLot.addFloor(1, 5);

        parkingLot.printAvailability();

        System.out.println("========== 15 vehicles entering via 5 gates simultaneously ==========\n");

        ExecutorService executor = Executors.newFixedThreadPool(5);

        for (int i = 1; i <= 15; i++) {
            final int vehicleNumber = i;
            executor.submit(() -> {
                try {
                    Vehicle v = vehicleNumber % 3 == 0
                        ? new Bike("KA-01-" + vehicleNumber)
                        : new Car("KA-01-" + vehicleNumber);

                    Ticket t = parkingLot.parkVehicle(v);

                    if (t != null) {
                        System.out.println("[PARKED]   plate=" + t.getPlateNumber()
                            + " | floor=" + t.getFloorNumber()
                            + " | slot="  + t.getSlotNumber());
                    } else {
                        System.out.println("[REJECTED] plate=KA-01-" + vehicleNumber + " | No spot available");
                    }

                } catch (Exception e) {
                    System.out.println("Parking failed for vehicle " + vehicleNumber + ": " + e.getMessage());
                }
            });
        }

        executor.shutdown();
        executor.awaitTermination(10, TimeUnit.SECONDS);

        parkingLot.printAvailability();

        System.out.println("Expected: 10 parked (10 total spots), 5 rejected\n");
    }
}
