package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class TriangularPark {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Declaring variables
        double side1, side2, side3;
        double targetDistance = 5000;

        // Getting user input
        System.out.print("Enter first side in meters: ");
        side1 = input.nextDouble();
        System.out.print("Enter second side in meters: ");
        side2 = input.nextDouble();
        System.out.print("Enter third side in meters: ");
        side3 = input.nextDouble();

        // Calculating perimeter
        double perimeter = side1 + side2 + side3;

        // Calculating number of rounds
        double numberOfRounds = targetDistance / perimeter;

        // Displaying result
        System.out.println("The total number of rounds the athlete will run is " + numberOfRounds + " to complete 5 km");

        input.close();
    }
}