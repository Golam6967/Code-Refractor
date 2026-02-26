package edu.iutcs.cr.utils;

import java.util.Scanner;

public final class ConsoleInput {

    private static final Scanner SCANNER = new Scanner(System.in);

    private ConsoleInput() {}

    public static String readString(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine();
    }

    public static int readInt(String prompt) {
        System.out.print(prompt);
        while (!SCANNER.hasNextInt()) {
            SCANNER.nextLine();
            System.out.print(prompt);
        }
        int val = SCANNER.nextInt();
        SCANNER.nextLine();
        return val;
    }

    public static boolean readBoolean(String prompt) {
        System.out.print(prompt);
        while (!SCANNER.hasNextBoolean()) {
            SCANNER.nextLine();
            System.out.print(prompt);
        }
        boolean val = SCANNER.nextBoolean();
        SCANNER.nextLine();
        return val;
    }

    public static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!SCANNER.hasNextDouble()) {
            SCANNER.nextLine();
            System.out.print(prompt);
        }
        double val = SCANNER.nextDouble();
        SCANNER.nextLine();
        return val;
    }
}
