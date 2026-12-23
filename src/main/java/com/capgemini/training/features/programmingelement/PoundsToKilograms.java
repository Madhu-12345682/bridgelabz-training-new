package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declaring variables
        double weightInPounds;
        double kilogramsPerPound = 0.45359237;

        // Getting user input
        System.out.print("Enter weight in pounds: ");
        weightInPounds = input.nextDouble();

        // Converting pounds into kilograms
        double weightInKg = weightInPounds * kilogramsPerPound;

        // Displaying result
        System.out.println("The weight of the person in pounds is " + weightInPounds + " and in kg is " + weightInKg);

        input.close();
    }
}