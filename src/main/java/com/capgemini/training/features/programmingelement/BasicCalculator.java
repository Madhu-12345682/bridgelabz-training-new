package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class BasicCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Declaring variables
        double number1;
        double number2;

        // Getting user input
        System.out.print("Enter first number: ");
        number1 = input.nextDouble();
        System.out.print("Enter second number: ");
        number2 = input.nextDouble();

        // Performing arithmetic operations
        double addition = number1 + number2;
        double subtraction = number1 - number2;
        double multiplication = number1 * number2;

        // Displaying results
        System.out.println("Addition: " + addition);
        System.out.println("Subtraction: " + subtraction);
        System.out.println("Multiplication: " + multiplication);

        // Check division by zero
        if (number2 != 0) {
            double division = number1 / number2;
            System.out.println("Division: " + division);
        } else {
            System.out.println("Division is not possible by zero.");
        }

        input.close();
    }
}