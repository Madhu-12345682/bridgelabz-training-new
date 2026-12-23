package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class FeetToYardsMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Declaring variables
        double distanceInFeet;
        double feetPerYard = 3;
        double feetPerMile = 5280;

        // Getting user input
        System.out.print("Enter distance in feet: ");
        distanceInFeet = input.nextDouble();

        // Converting feet into yards and miles
        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInFeet / feetPerMile;

        // Displaying result
        System.out.println("Distance in feet: " + distanceInFeet);
        System.out.println("Distance in yards: " + distanceInYards);
        System.out.println("Distance in miles: " + distanceInMiles);

        input.close();
    }
}