package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class TriangleArea {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declaring variables
        double baseInInches;
        double heightInInches;
        double conversionFactor = 2.54;

        // Getting user input
        System.out.print("Enter triangle base in inches: ");
        baseInInches = input.nextDouble();
        System.out.print("Enter triangle height in inches: ");
        heightInInches = input.nextDouble();

        // Calculating area in square inches
        double areaInSquareInches = 0.5 * baseInInches * heightInInches;

        // Converting dimensions into centimeters
        double baseInCm = baseInInches * conversionFactor;
        double heightInCm = heightInInches * conversionFactor;

        // Calculating area in square centimeters
        double areaInSquareCm = 0.5 * baseInCm * heightInCm;

        // Displaying result
        System.out.println("The triangle area is " + areaInSquareInches + " square inches and " + areaInSquareCm + " square centimeters.");

        input.close();
    }
}