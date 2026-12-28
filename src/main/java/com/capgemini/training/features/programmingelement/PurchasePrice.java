package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class PurchasePrice {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declaring variables
        double unitPrice;
        int quantity;

        // Getting user input
        System.out.print("Enter unit price: ");
        unitPrice = input.nextDouble();
        System.out.print("Enter quantity: ");
        quantity = input.nextInt();

        // Calculating total price
        double totalPrice = unitPrice * quantity;

        // Displaying result
        System.out.println("The total purchase price is INR " + totalPrice + " if the quantity is " + quantity + " and unit price is INR " + unitPrice);

        input.close();
    }
}