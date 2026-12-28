package com.capgemini.training.features.methods.level1;
import java.util.Scanner;
public class WindChill {
    public static double calculateWindChill(double temperature, double windSpeed) {
        return 35.74 + (0.6215 * temperature)
                + (0.4275 * temperature - 35.75) * Math.pow(windSpeed, 0.16);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter temperature in Fahrenheit: ");
        double temperature = sc.nextDouble();
        System.out.print("Enter wind speed in miles per hour: ");
        double windSpeed = sc.nextDouble();
        if (temperature > 50 || windSpeed <= 0) {
            System.out.println("Enter temperature of 50 or below and wind speed above zero.");
        } else {
            System.out.println("Wind Chill = " + calculateWindChill(temperature, windSpeed));
        }
        sc.close();
    }
}
