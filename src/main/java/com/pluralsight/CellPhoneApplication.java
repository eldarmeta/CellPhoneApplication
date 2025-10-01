package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        CellPhone myPhone = new CellPhone();

        System.out.print("What is the serial number? ");
        int serial = scanner.nextInt();
        scanner.nextLine();

        System.out.print("What model is the phone? ");
        String model = scanner.nextLine().trim();

        System.out.print("Who is the carrier? ");
        String carrier = scanner.nextLine().trim();

        System.out.print("What is the phone number? ");
        String phoneNumber = scanner.nextLine().trim();

        System.out.print("Who is the owner of the phone? ");
        String owner = scanner.nextLine().trim();

        myPhone.setSerialNumber(serial);
        myPhone.setModel(model);
        myPhone.setCarrier(carrier);
        myPhone.setPhoneNumber(phoneNumber);
        myPhone.setOwner(owner);

        System.out.println("\n=== Phone Details ===");
        System.out.println("Serial Number: " + myPhone.getSerialNumber());
        System.out.println("Model: " + myPhone.getModel());
        System.out.println("Carrier: " + myPhone.getCarrier());
        System.out.println("Phone Number: " + myPhone.getPhoneNumber());
        System.out.println("Owner: " + myPhone.getOwner());

    }
}
