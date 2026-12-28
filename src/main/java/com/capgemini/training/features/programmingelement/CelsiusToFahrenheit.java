package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class CelsiusToFahrenheit {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declaring variables
        double celsius;

        // Getting user input
        System.out.print("Enter temperature in Celsius: ");
        celsius = input.nextDouble();

        // Converting Celsius to Fahrenheit
        double fahrenheitResult = (celsius * 9 / 5) + 32;

        // Displaying result
        System.out.println("The " + celsius + " Celsius is " + fahrenheitResult + " Fahrenheit");

        input.close();
    }
}