package edu.iutcs.cr.system;

import edu.iutcs.cr.Invoice;
import edu.iutcs.cr.persons.Buyer;
import edu.iutcs.cr.persons.Seller;
import edu.iutcs.cr.vehicles.Vehicle;

import java.io.*;
import java.util.HashSet;
import java.util.Set;

/**
 * @author Raian Rahman
 * @since 4/19/2024
 */
public class DataStore {

    public void saveInvoices(Set<Invoice> invoices) {
        writeObject(invoices, "invoices.txt");
    }

    public Set<Invoice> loadInvoices() {
        Set<Invoice> invoices = new HashSet<>();
        invoices = (Set<Invoice>) readObject("invoices.txt");
        if (invoices == null) {
            invoices = new HashSet<>();
            saveInvoices(invoices);
        }
        return invoices;
    }

    public void saveBuyers(Set<Buyer> buyers) {
        writeObject(buyers, "buyers.txt");
    }

    public Set<Buyer> loadBuyers() {
        Set<Buyer> buyers = new HashSet<>();
        buyers = (Set<Buyer>) readObject("buyers.txt");
        if (buyers == null) {
            buyers = new HashSet<>();
            saveBuyers(buyers);
        }
        return buyers;
    }

    public void saveSellers(Set<Seller> sellers) {
        writeObject(sellers, "sellers.txt");
    }

    public Set<Seller> loadSellers() {
        Set<Seller> sellers = new HashSet<>();
        sellers = (Set<Seller>) readObject("sellers.txt");
        if (sellers == null) {
            sellers = new HashSet<>();
            saveSellers(sellers);
        }
        return sellers;
    }

    public void saveVehicles(Set<Vehicle> vehicles) {
        writeObject(vehicles, "cars.txt");
    }

    public Set<Vehicle> loadVehicles() {
        Set<Vehicle> vehicles = new HashSet<>();
        vehicles = (Set<Vehicle>) readObject("cars.txt");
        if (vehicles == null) {
            vehicles = new HashSet<>();
            saveVehicles(vehicles);
        }
        return vehicles;
    }

    private void writeObject(Object obj, String fileName) {
        try (ObjectOutputStream outputStream = new ObjectOutputStream(new FileOutputStream(fileName))) {
            outputStream.writeObject(obj);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private Object readObject(String fileName) {
        try (ObjectInputStream inputStream = new ObjectInputStream(new FileInputStream(fileName))) {
            return inputStream.readObject();
        } catch (IOException | ClassNotFoundException e) {
            return null;
        }
    }
}
