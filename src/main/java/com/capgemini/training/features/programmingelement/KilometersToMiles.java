package com.capgemini.training.features.programmingelement;
class KilometersToMiles {
    public static void main(String[] args) {
        // Declaring variables
        double kilometers = 10.8;
        double milesPerKilometer = 0.621371;
        // Calculating miles
        double miles = kilometers * milesPerKilometer;
        // Displaying result
        System.out.println("The distance " + kilometers + " km in miles is " + miles);
    }
}