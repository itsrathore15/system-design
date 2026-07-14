# Parking Lot System

A low-level design (LLD) implementation of a parking lot in Java. It lets vehicles park and unpark, calculates parking fees, and handles multiple customers arriving at the same time (concurrency).

## What it does

1. Creates a parking lot with floors, spots, and gates.
2. A customer arrives and gets an available spot along with a ticket.
3. When the customer leaves, the fee is calculated based on time parked, payment is made, and the spot is freed.
4. Multiple customers are simulated as threads to test concurrent parking.

## Project structure

```
src/main/java/
├── Main.java                  # Entry point — sets up the lot and runs the simulation
│
├── enums/
│   ├── VehicleType.java        # CAR, BIKE, etc.
│   ├── GateType.java           # ENTRY, EXIT
│   └── TimeSlots.java          # MORNING/AFTERNOON/EVENING with their rates
│
├── model/
│   ├── ParkingLot.java         # Holds floors and gates; builds them on creation
│   ├── ParkingFloor.java       # Holds the spots on a floor
│   ├── ParkingSpot.java        # A single spot; occupy/release with a lock for thread safety
│   ├── ParkingGate.java        # Entry/exit gate
│   ├── Vehicle.java            # A vehicle
│   ├── Customer.java           # A customer (id, name, vehicle type, number)
│   └── Ticket.java             # Issued on parking; tracks entry/exit time and amount
│
├── service/
│   └── ParkingLotService.java  # Core logic: find a spot, park, unpark, charge fee
│
├── strategy/
│   ├── pricing/                # How the fee is calculated (Strategy pattern)
│   │   ├── PricingStrategy.java
│   │   ├── HourlyPricingStrategy.java   # flat hourly rate
│   │   └── TimePricingStrategy.java     # rate based on time slot
│   └── payment/                # How the customer pays (Strategy pattern)
│       ├── PaymentStrategy.java
│       ├── CardPaymentStrategy.java
│       └── UpiPaymentStrategy.java
│
└── simulation/
    └── CustomerTask.java       # Runnable — one customer's park → wait → unpark flow
```

## Key design points

- **Strategy pattern** is used for both pricing (hourly vs. time-slot based) and payment (card vs. UPI), so new pricing or payment options can be added without changing the core logic.
- **Thread safety**: each `ParkingSpot` uses a `ReentrantLock` in its `occupy()`/`release()` methods so two customers can't grab the same spot at once.
- **Concurrency simulation**: `Main.java` starts several `CustomerTask` threads at once to mimic real customers arriving together.

## How to run

Build and run with Maven:

```bash
mvn compile
mvn exec:java -Dexec.mainClass="Main"
```

The simulation creates 4 customers who park, wait, and then unpark — the console output shows each step (spot assigned, ticket created, fee, payment, spot released).
