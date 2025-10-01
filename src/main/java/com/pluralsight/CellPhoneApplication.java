package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CellPhone cellPhone1 = new CellPhone();
        System.out.println("=== Enter details for Phone 1 ===");
        System.out.print("Serial Number: ");
        cellPhone1.setSerialNumber(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Model: ");
        cellPhone1.setModel(scanner.nextLine().trim());

        System.out.print("Carrier: ");
        cellPhone1.setCarrier(scanner.nextLine().trim());

        System.out.print("Phone Number: ");
        cellPhone1.setPhoneNumber(scanner.nextLine().trim());

        System.out.print("Owner: ");
        cellPhone1.setOwner(scanner.nextLine().trim());

        CellPhone cellPhone2 = new CellPhone();
        System.out.println("\n=== Enter details for Phone 2 ===");
        System.out.print("Serial Number: ");
        cellPhone2.setSerialNumber(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Model: ");
        cellPhone2.setModel(scanner.nextLine().trim());

        System.out.print("Carrier: ");
        cellPhone2.setCarrier(scanner.nextLine().trim());

        System.out.print("Phone Number: ");
        cellPhone2.setPhoneNumber(scanner.nextLine().trim());

        System.out.print("Owner: ");
        cellPhone2.setOwner(scanner.nextLine().trim());

        System.out.println("\n=== Phone Details ===");
        display(cellPhone1);
        display(cellPhone2);

        System.out.println("\n=== Dialing Simulation ===");
        cellPhone1.dial(cellPhone2.getPhoneNumber());
        cellPhone2.dial(cellPhone1.getPhoneNumber());
    }

    public static void display(CellPhone phone) {
        System.out.println("Owner: " + phone.getOwner());
        System.out.println("Model: " + phone.getModel());
        System.out.println("Carrier: " + phone.getCarrier());
        System.out.println("Phone Number: " + phone.getPhoneNumber());
        System.out.println("Serial Number: " + phone.getSerialNumber());
        System.out.println("---------------------------");
    }
}
