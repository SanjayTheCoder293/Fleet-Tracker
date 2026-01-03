package com.controlconstructs;

import java.util.Scanner;

public class FleetTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean active = true;

        while (active) {
            System.out.println("\n--- Fleet Management System ---");
            System.out.println("1. Analyze Delivery Batch");
            System.out.println("2. Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("How many trucks in this batch? ");
                int truckCount = sc.nextInt();

                for (int i = 1; i <= truckCount; i++) {
                    System.out.println("\nTruck #" + i);
                    System.out.print("Enter Miles Driven: ");
                    double miles = sc.nextDouble();
                    System.out.print("Enter Fuel Consumed (Gallons): ");
                    double fuel = sc.nextDouble();

                    double mpg = miles / fuel;
                    System.out.printf("Efficiency: %.2f MPG\n", mpg);

                    // If-Else Logic
                    if (mpg < 15) {
                        System.out.println("STATUS: [RED] - Schedule Maintenance!");
                    } else if (mpg <= 25) {
                        System.out.println("STATUS: [YELLOW] - Standard Performance.");
                    } else {
                        System.out.println("STATUS: [GREEN] - High Efficiency.");
                    }
                }
            } else if (choice == 2) {
                active = false;
                System.out.println("Logging out...");
            } else {
                System.out.println("Invalid option.");
            }
        }
        sc.close();
    }
}