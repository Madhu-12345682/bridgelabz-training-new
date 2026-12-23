package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class HeightConversion {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Declaring variables
        double heightInCm;
        double inchesPerFoot = 12;
        double cmPerInch = 2.54;
        // Getting user input
        System.out.print("Enter your height in centimeters: ");
        heightInCm = input.nextDouble();
        // Converting centimeters into total inches
        double totalInches = heightInCm / cmPerInch;
        // Calculating feet and remaining inches
        int feet = (int) (totalInches / inchesPerFoot);
        double remainingInches = totalInches % inchesPerFoot;
        // Displaying result
        System.out.println("Your height in cm is " + heightInCm + " while in feet is " + feet + " and remaining inches is " + remainingInches);

        input.close();
    }
}