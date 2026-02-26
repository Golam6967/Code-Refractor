package edu.iutcs.cr.utils;

public final class PaymentProcessor {

    private PaymentProcessor() {}

    public static boolean askPayment() {
        return ConsoleInput.readBoolean("Is payment done (true/false): ");
    }
}
