package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class CalculateDiscountInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declaring variables
        double fee;
        double discountPercent;

        // Getting user input
        System.out.print("Enter university fee: ");
        fee = input.nextDouble();
        System.out.print("Enter discount percentage: ");
        discountPercent = input.nextDouble();

        // Calculating discount
        double discount = (fee * discountPercent) / 100;

        // Calculating final fee
        double finalFee = fee - discount;

        // Displaying result
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);
		input.close();
    }
}