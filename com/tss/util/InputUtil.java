package com.tss.util;

import java.util.Scanner;

public class InputUtil {

    private static final Scanner scanner = new Scanner(System.in);

    public static int readInt(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextInt()) {
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            }
            System.out.println("Invalid input. Please enter an integer.");
            scanner.next();
        }
    }

    public static double readDouble(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextDouble()) {
                double value = scanner.nextDouble();
                scanner.nextLine();
                return value;
            }
            System.out.println("Invalid input. Please enter a number.");
            scanner.next();
        }
    }

    public static String readString(String message) {
        System.out.print(message);
        return scanner.nextLine();
    }

    public static boolean readBoolean(String message) {
        while (true) {
            System.out.print(message);
            if (scanner.hasNextBoolean()) {
                boolean value = scanner.nextBoolean();
                scanner.nextLine();
                return value;
            }
            System.out.println("Invalid input. Please enter a boolean.");
            scanner.next();
        }
    }

    public static boolean createNext(){
        while (true) {
            String input =  readString("Do you want to create next ? ");
            if(input.trim().equalsIgnoreCase("yes")){
                return true;
            } else if (input.trim().equalsIgnoreCase("no")) {
                return false;
            }else{
                System.out.println("Invalid input. Please enter a valid option (Yes/No)");
            }
        }
    }
}