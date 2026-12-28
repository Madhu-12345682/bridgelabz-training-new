package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class DoubleOpt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Declaring variables
        double a, b, c;
        // Getting user input
        System.out.print("Enter value of a: ");
        a = input.nextDouble();
        System.out.print("Enter value of b: ");
        b = input.nextDouble();
        System.out.print("Enter value of c: ");
        c = input.nextDouble();

        // Performing double operations
        double result1 = a + b * c;
        double result2 = a * b + c;
        double result3 = c + a / b;
        double result4 = a % b + c;

        // Displaying results
        System.out.println("The results of Double Operations are " + result1 + ", " + result2 + ", " + result3 + ", and " + result4);

        input.close();
    }
}