package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class SwapNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declaring variables
        int number1;
        int number2;

        // Getting user input
        System.out.print("Enter first number: ");
        number1 = input.nextInt();
        System.out.print("Enter second number: ");
        number2 = input.nextInt();

        // Swapping numbers using a temporary variable
        int temporary = number1;
        number1 = number2;
        number2 = temporary;

        // Displaying swapped numbers
        System.out.println("The swapped numbers are " + number1 + " and " + number2);

        input.close();
    }
}