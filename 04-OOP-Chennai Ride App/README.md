# Chennai Ride App (Java OOP)

A console ride-booking app for Chennai built to demonstrate Object-Oriented Programming in Java.

## Run

Requires JDK 11 or newer.

Linux / macOS:
    chmod +x run.sh && ./run.sh

Windows:
    run.bat

Manual:
    javac -d out $(find src -name "*.java")
    java -cp out com.chennairide.Main

## OOP concepts used

| Concept       | Where |
|---------------|-------|
| Abstraction   | `Vehicle` (abstract class), `Person` |
| Inheritance   | `Bike`, `Auto`, `Cab`, `PremiumCab` extend `Vehicle`; `Driver`, `Rider` extend `Person`; custom exceptions extend `RideException` |
| Polymorphism  | `calculateFare()` behaves differently per vehicle (auto night charge, premium tax); `getRole()` |
| Encapsulation | Private fields with getters/setters; wallet only changes via `topUp()` / `pay()` |
| Enums         | `Location`, `VehicleType` (factory), `PaymentMethod`, `RideStatus` |
| Exceptions    | `NoDriverAvailableException`, `InsufficientBalanceException` |
| Collections / Streams | Driver matching and ride history in `RideService` |

## Structure

    src/com/chennairide/
      Main.java                 console UI
      model/                    Vehicle, Bike, Auto, Cab, PremiumCab, Person, Driver, Rider, Ride, Location ...
      service/RideService.java  booking, nearest-driver matching, completion, cancel, rating
      data/SampleData.java      sample Chennai drivers
      exception/                custom exceptions

## Fare rules

| Vehicle | Base | Per km | Extra |
|---------|------|--------|-------|
| Bike    | Rs.20 | Rs.8  | - |
| Auto    | Rs.30 | Rs.14 | +50% from 10 PM to 5 AM |
| Cab     | Rs.50 | Rs.18 | - |
| Premium | Rs.80 | Rs.28 | +5% tax |
