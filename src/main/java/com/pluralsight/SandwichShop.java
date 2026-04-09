package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Select sandwich size (1 for Regular, 2 for Large): ");
        int size = scan.nextInt();
        double basePrice = 0;

        if (size == 1) {
            basePrice = 5.45;
        } else if (size == 2) {
            basePrice = 8.95;
        } else {
            System.out.println("Invalid selection.");
            return;
        }

        System.out.print("Enter your age: ");
        int age = scan.nextInt();
        double discount = 0.0;

        if (age <= 17) {
            discount = 0.10;
        } else if (age >= 65) {
            discount = 0.20;
        }

        double finalPrice = basePrice * (1 - discount);
        System.out.printf("The cost of the sandwich is: $%.2f%n", finalPrice);
    }
}