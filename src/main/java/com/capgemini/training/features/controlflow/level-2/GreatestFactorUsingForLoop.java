package com.capgemini.training.features.controlflow.level2;

import java.util.Scanner;

public class GreatestFactorUsingForLoop {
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

            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }

            System.out.println("Greatest factor: " + greatestFactor);
        }

        input.close();
    }
}