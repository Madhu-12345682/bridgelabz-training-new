package com.capgemini.training.features.programmingelement;
import java.util.Scanner;

// Program to calculate maximum possible handshakes

class MaximumHandshakes {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declare variables
        int numberOfStudents;

        // Get user input
        System.out.print("Enter number of students: ");
        numberOfStudents = input.nextInt();

        // Calculate maximum handshakes
        int maximumHandshakes =
                (numberOfStudents * (numberOfStudents - 1)) / 2;

        // Display result
        System.out.println("The maximum number of possible handshakes is " +
                           maximumHandshakes);

        input.close();
    }
}