# Refactoring summary

## Overview

This refactor centralizes input/output, removes interactive I/O from domain objects, reduces duplicated persistence code, and introduces factory helpers. The goal was to improve separation of concerns, testability, and single responsibility.

## Files changed and code smells addressed

- `src/edu/iutcs/cr/persons/Person.java`: Had interactive input in the default constructor and setters (code smell: SRP violation, hard to test). Refactor: removed interactive I/O; added parameterized constructor and non-interactive setters.
- `src/edu/iutcs/cr/persons/Buyer.java`: Interactive input in constructor/setter (SRP, testability). Refactor: added parameterized constructor; interactive creation moved to factory.
- `src/edu/iutcs/cr/persons/Seller.java`: Added parameterized constructor for factory creation.
- `src/edu/iutcs/cr/vehicles/Vehicle.java`: Interactive input inside constructor and setters (SRP, duplication). Refactor: removed interactive I/O, added parameterized constructor and non-interactive setters.
- `src/edu/iutcs/cr/vehicles/*` (Bus, Car, Hatchback, Sedan, SUV): Each subclass contained console input; moved to parameterized constructors and non-interactive setters.
- `src/edu/iutcs/cr/ShoppingCart.java`: Used local `Scanner` repeatedly (duplication). Refactor: switched to `ConsoleInput` utility.
- `src/edu/iutcs/cr/Invoice.java`: Performed payment input inside domain object (SRP). Refactor: removed interactive payment; now accepts payment status in constructor.
- `src/edu/iutcs/cr/SystemFlowRunner.java`: Scattered object creation and I/O logic (Feature envy, SRP). Refactor: uses `PersonFactory`, `VehicleFactory`, and `PaymentProcessor` to centralize I/O and creation.
- `src/edu/iutcs/cr/system/DataStore.java`: Repetitive serialization code (duplication). Refactor: extracted `readObject`/`writeObject` helpers to reduce duplication and centralize error handling.

## New helper/factory classes (design patterns used)

- `src/edu/iutcs/cr/utils/ConsoleInput.java` (Utility): Centralizes console I/O and avoids repeated `Scanner` usage.
- `src/edu/iutcs/cr/utils/PersonFactory.java` (Factory): Encapsulates how `Buyer` and `Seller` are built from console input (Factory Method pattern).
- `src/edu/iutcs/cr/utils/VehicleFactory.java` (Factory): Encapsulates creation of vehicle subtypes from console input.
- `src/edu/iutcs/cr/utils/PaymentProcessor.java` (Facade/Strategy): Small façade for payment input; isolates payment concerns.

## Design patterns applied

- Factory Method: `PersonFactory` and `VehicleFactory` centralize creation and isolate interactive input from domain models.
- Utility/Facade: `ConsoleInput` and `PaymentProcessor` centralize and simplify I/O concerns.
- Extract Method: `DataStore` extraction of `readObject`/`writeObject` reduces duplication and clarifies responsibilities.

## Notes and next steps

- Remaining tasks: run and compile the project to catch any API mismatches. Unit tests would be straightforward now that domain objects are non-interactive.
- Larger refactors possible: introduce Repository pattern for data access, Dependency Injection for `SystemDatabase`/`DataStore`, and separate Console UI into its own module.

If you want, I can:

- Run a quick `javac` to compile and show errors.
- Continue refactoring to add repositories and DI.

## Car Hut

Car hut is an offline car showroom management system. To run this application on your local setup:

- Clone this repository
- Run ` javac -d out -sourcepath src src/edu/iutcs/cr/*.java src/edu/iutcs/cr/persons/*.java src/edu/iutcs/cr/system/*.java src/edu/iutcs/cr/vehicles/*.java` to compile the classes
- Run `java -cp .\out edu.iutcs.cr.Main` to start the program
