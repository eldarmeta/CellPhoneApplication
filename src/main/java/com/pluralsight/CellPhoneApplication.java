package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    public static void main(String[] args) {

        CellPhone cellPhone1 = new CellPhone(1234, "iPhone 15","At&t",  "800-555-1111", "Dana Wyatt");
        CellPhone cellPhone2 = new CellPhone(5678, "Samsung Galaxy","Verizon", "800-555-2222", "John Londot");

        CellPhone cellPhone3 = new CellPhone(9999, "Pixel 9","T-Mobile", "800-555-3333", "Mollie Brat");

        display(cellPhone1);
        display(cellPhone2);
        display(cellPhone3);

        System.out.println("\n=== Dialing Simulation ===");
        cellPhone1.dial(cellPhone2.getPhoneNumber());
        cellPhone2.dial(cellPhone3);
        cellPhone3.dial(cellPhone1);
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
