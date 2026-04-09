package com.pluralsight;

import java.util.Scanner;

public class SandwichShop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double price = 0;

        System.out.println("What size sandwich would you like?: ");
        System.out.println("(1)Regular sandwich: $5.45  (2)Large sandwich: $8.95");
        int size = input.nextInt();

        if (size == 1) {
             price = 5.45;
        }
        else if (size == 2) {
             price = 8.95;
        }
        else {
            System.out.println("Invalid sandwich size.");
        }
        
        System.out.print("Whats your age?: ");
        int age = input.nextInt();

        if (age <= 17) {
            price = price - (price * .10);
        }
        else if (age >= 65) {
            price  = price - (price * .20);
        }
        else  {
            System.out.println("No Discount.");
        }
        System.out.printf("Your total is: $%.2f",price);
    }
}
