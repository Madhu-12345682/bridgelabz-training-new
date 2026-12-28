package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class SquareSide {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        // Declaring variables
        double perimeter;
        // Getting user input
        System.out.print("Enter the perimeter of the square: ");
        perimeter = input.nextDouble();

        // Calculating side
        double side = perimeter / 4;

        // Displaying result
        System.out.println("The length of the side is " + side + " whose perimeter is " + perimeter);

        input.close();
    }
}