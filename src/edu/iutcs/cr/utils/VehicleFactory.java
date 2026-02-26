package edu.iutcs.cr.utils;

import edu.iutcs.cr.vehicles.*;

public final class VehicleFactory {

    private VehicleFactory() {}

    public static Bus createBus() {
        String reg = ConsoleInput.readString("Enter registration number: ");
        String make = ConsoleInput.readString("Enter make: ");
        String model = ConsoleInput.readString("Enter model: ");
        String year = ConsoleInput.readString("Enter year: ");
        double price = ConsoleInput.readDouble("Enter price: ");
        int capacity = ConsoleInput.readInt("Enter passenger capacity: ");

        Bus b = new Bus(reg, make, model, year, price, capacity);
        return b;
    }

    public static Car createCar() {
        String reg = ConsoleInput.readString("Enter registration number: ");
        String make = ConsoleInput.readString("Enter make: ");
        String model = ConsoleInput.readString("Enter model: ");
        String year = ConsoleInput.readString("Enter year: ");
        double price = ConsoleInput.readDouble("Enter price: ");
        int seating = ConsoleInput.readInt("Enter seating capacity: ");

        Car c = new Car(reg, make, model, year, price, seating);
        return c;
    }

    public static Hatchback createHatchback() {
        String reg = ConsoleInput.readString("Enter registration number: ");
        String make = ConsoleInput.readString("Enter make: ");
        String model = ConsoleInput.readString("Enter model: ");
        String year = ConsoleInput.readString("Enter year: ");
        double price = ConsoleInput.readDouble("Enter price: ");
        boolean compact = ConsoleInput.readBoolean("Is the hatchback compact? (true/false): ");

        Hatchback h = new Hatchback(reg, make, model, year, price, compact);
        return h;
    }

    public static Sedan createSedan() {
        String reg = ConsoleInput.readString("Enter registration number: ");
        String make = ConsoleInput.readString("Enter make: ");
        String model = ConsoleInput.readString("Enter model: ");
        String year = ConsoleInput.readString("Enter year: ");
        double price = ConsoleInput.readDouble("Enter price: ");
        boolean hasSunroof = ConsoleInput.readBoolean("Does the sedan have a sunroof? (true/false): ");

        Sedan s = new Sedan(reg, make, model, year, price, hasSunroof);
        return s;
    }

    public static SUV createSUV() {
        String reg = ConsoleInput.readString("Enter registration number: ");
        String make = ConsoleInput.readString("Enter make: ");
        String model = ConsoleInput.readString("Enter model: ");
        String year = ConsoleInput.readString("Enter year: ");
        double price = ConsoleInput.readDouble("Enter price: ");
        boolean offRoad = ConsoleInput.readBoolean("Is the SUV for off-road use? (true/false): ");

        SUV s = new SUV(reg, make, model, year, price, offRoad);
        return s;
    }
}
