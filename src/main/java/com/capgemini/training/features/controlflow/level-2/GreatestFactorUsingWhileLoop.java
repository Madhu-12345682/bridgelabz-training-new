package com.capgemini.training.features.controlflow.level2;

import java.util.Scanner;

public class GreatestFactorUsingWhileLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number.");
        } else if (number == 1) {
            System.out.println("Greatest factor: 1");
        } else {
            int greatestFactor = 1;
            int counter = number - 1;

            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }

                counter--;
            }

            System.out.println("Greatest factor: " + greatestFactor);
        }

        input.close();
    }
}