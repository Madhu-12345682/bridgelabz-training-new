package com.capgemini.training.features.programmingelement;
class CalculateEarthVolume {
    public static void main(String[] args) {
        // Declaring variables
        double radiusInKm = 6378;
        double conversionFactor = 1.60934;
        double pi = 3.14159;
        double fourByThree = 4.0 / 3.0;

        // Calculating radius in miles
        double radiusInMiles = radiusInKm / conversionFactor;

        // Calculating volume in cubic kilometers
        double volumeInKm = fourByThree * pi * radiusInKm * radiusInKm * radiusInKm;

        // Calculating volume in cubic miles
        double volumeInMiles = fourByThree * pi * radiusInMiles * radiusInMiles * radiusInMiles;

        // Displaying result
        System.out.println("The volume of Earth in cubic kilometers is " + volumeInKm + " and cubic miles is " + volumeInMiles);
    }
}