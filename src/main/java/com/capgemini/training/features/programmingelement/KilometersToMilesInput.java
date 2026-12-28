package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class KilometersToMilesInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Declaring variables
        double kilometers;
        double milesPerKilometer = 0.621371;
        // Getting user input
        System.out.print("Enter distance in kilometers: ");
        kilometers = input.nextDouble();
        // Calculating miles
        double miles = kilometers * milesPerKilometer;
        // Displaying result
        System.out.println("The total miles is " + miles + " mile for the given " + kilometers + " km");
        input.close();
    }
}