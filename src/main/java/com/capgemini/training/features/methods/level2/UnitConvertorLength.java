package com.capgemini.training.features.methods.level2;
import java.util.Scanner;
public class UnitConvertorLength {
    public static double convertYardsToFeet(double yards) {
        return yards * 3;
    }
    public static double convertFeetToYards(double feet) {
        return feet * 0.333333;
    }
    public static double convertMetersToInches(double meters) {
        return meters * 39.3701;
    }
    public static double convertInchesToMeters(double inches) {
        return inches * 0.0254;
    }
    public static double convertInchesToCm(double inches) {
        return inches * 2.54;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter yards: ");
        double yards = sc.nextDouble();
        System.out.print("Enter feet: ");
        double feet = sc.nextDouble();
        System.out.print("Enter meters: ");
        double meters = sc.nextDouble();
        System.out.print("Enter inches: ");
        double inches = sc.nextDouble();
        System.out.println("Yards to feet = " + convertYardsToFeet(yards));
        System.out.println("Feet to yards = " + convertFeetToYards(feet));
        System.out.println("Meters to inches = " + convertMetersToInches(meters));
        System.out.println("Inches to meters = " + convertInchesToMeters(inches));
        System.out.println("Inches to centimeters = " + convertInchesToCm(inches));
        sc.close();
    }
}
