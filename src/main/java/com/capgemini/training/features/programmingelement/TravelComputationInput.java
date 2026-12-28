package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class TravelComputationInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Getting travel details
        System.out.print("Enter traveller name: ");
        String name = input.nextLine();
        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();
        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();
        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        // Getting distances in miles
        System.out.print("Enter distance from starting city to via city: ");
        double distanceFromToVia = input.nextDouble();
        System.out.print("Enter distance from via city to destination: ");
        double distanceViaToFinalCity = input.nextDouble();

        // Getting travel time in minutes
        System.out.print("Enter first journey time in minutes: ");
        int timeFromToVia = input.nextInt();
        System.out.print("Enter second journey time in minutes: ");
        int timeViaToFinalCity = input.nextInt();

        // Calculate total distance and time
        double totalDistance = distanceFromToVia + distanceViaToFinalCity;
        int totalTime = timeFromToVia + timeViaToFinalCity;

        // Displaying result
        System.out.println("The total distance travelled by " + name + " from " + fromCity + " to " + toCity + " via " + viaCity + " is " + totalDistance + " miles and the total time taken is " + totalTime + " minutes");

        input.close();
    }
}