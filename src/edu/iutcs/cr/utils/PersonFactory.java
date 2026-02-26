package edu.iutcs.cr.utils;

import edu.iutcs.cr.persons.Buyer;
import edu.iutcs.cr.persons.Seller;

public final class PersonFactory {

    private PersonFactory() {}

    public static Buyer createBuyer() {
        String name = ConsoleInput.readString("Enter name: ");
        String id = ConsoleInput.readString("Enter id: ");
        String email = ConsoleInput.readString("Enter email: ");
        String paymentMethod = ConsoleInput.readString("Enter payment method: ");
        return new Buyer(name, id, email, paymentMethod);
    }

    public static Seller createSeller() {
        String name = ConsoleInput.readString("Enter name: ");
        String id = ConsoleInput.readString("Enter id: ");
        String email = ConsoleInput.readString("Enter email: ");
        return new Seller(name, id, email);
    }
}
