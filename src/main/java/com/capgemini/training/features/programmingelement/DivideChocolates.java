package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class DivideChocolates {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declaring variables
        int numberOfChocolates;
        int numberOfChildren;

        // Getting user input
        System.out.print("Enter number of chocolates: ");
        numberOfChocolates = input.nextInt();
        System.out.print("Enter number of children: ");
        numberOfChildren = input.nextInt();

        // Calculating chocolates per child
        int chocolatesPerChild = numberOfChocolates / numberOfChildren;

        // Calculating remaining chocolates
        int remainingChocolates = numberOfChocolates % numberOfChildren;

        // Displaying result
        System.out.println("The number of chocolates each child gets is " + chocolatesPerChild + " and the number of remaining chocolates are " + remainingChocolates);

        input.close();
    }
}