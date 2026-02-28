# Smart Parking Lot — LLD (Java)

---

## Folder Structure

```
parking-lld/
├── src/
│   ├── Main.java
│   ├── vehicle/
│   │   ├── Vehicle.java
│   │   ├── Car.java
│   │   └── Bike.java
│   ├── factory/
│   │   ├── VehicleFactory.java
│   │   └── PaymentFactory.java
│   ├── payment/
│   │   ├── Payment.java
│   │   ├── CarPay.java
│   │   └── BikePay.java
│   ├── spot/
│   │   └── ParkingSpot.java
│   ├── floor/
│   │   └── Floor.java
│   ├── ticket/
│   │   └── Ticket.java
│   └── core/
│       └── ParkingLot.java
├── schema.sql
└── README.md
```

---

## Design Patterns

| Pattern     | Class              | Purpose                                         |
|-------------|--------------------|-------------------------------------------------|
| Factory     | VehicleFactory     | Create Car / Bike without exposing constructors |
| Factory     | PaymentFactory     | User picks payment mode — cash / upi / card     |
| Strategy    | Payment interface  | Swap pricing logic per vehicle type             |
| Singleton   | ParkingLot         | One global instance of the parking lot          |
| Composition | Floor → Spot → Veh.| Real-world HAS-A relationships                  |

---

## Data Model & Cardinality

```
floors  1 ──────────< parking_spots
                           │
                           │ 1
                           │
                           ∨
vehicles  1 ──────────< tickets >──────────
```

| Relationship                | Cardinality | Meaning                              |
|-----------------------------|-------------|--------------------------------------|
| floor → parking_spots       | 1 : N       | One floor has many spots             |
| parking_spot → tickets      | 1 : N       | One spot is used across many visits  |
| vehicle → tickets           | 1 : N       | One vehicle makes many visits        |
| ticket → vehicle            | N : 1       | Each ticket belongs to one vehicle   |
| ticket → parking_spot       | N : 1       | Each ticket maps to one spot         |

`tickets` is the central fact / transaction table that joins `vehicles` and `parking_spots`.

See `schema.sql` for the full SQL schema with foreign keys and indexes.

---

## Concurrency

| Mechanism             | Where              | What it protects                          |
|-----------------------|--------------------|-------------------------------------------|
| `volatile`            | ParkingSpot.isFree | Visibility across threads                 |
| `ReentrantLock`       | ParkingSpot.park() | Atomic check-and-set per spot             |
| Double-checked lock   | ParkingLot.getInstance() | Thread-safe Singleton creation      |
| `ConcurrentHashMap`   | activeTickets      | Thread-safe ticket tracking               |

---

## How to Run

```bash
cd parking-lld/src

# Compile
javac -d ../out \
  vehicle/*.java \
  factory/*.java \
  payment/*.java \
  spot/*.java \
  floor/*.java \
  ticket/*.java \
  core/*.java \
  Main.java

# Run
java -cp ../out Main
```

---

## How to Extend

**Add a new vehicle type (e.g. Truck)**
1. Create `vehicle/Truck.java` extending `Vehicle`
2. Add `case "truck"` in `VehicleFactory`
3. Create `payment/TruckPay.java` implementing `Payment`
4. Add `case "truck"` in `PaymentFactory`

**Add a payment mode with surcharge (e.g. Card + 2%)**
1. Create `payment/CardPayment.java` implementing `Payment` with surcharge logic
2. Return it from `PaymentFactory.getPaymentByMode()` when mode is `"card"`
