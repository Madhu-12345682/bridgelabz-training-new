package com.capgemini.training.features.controlflow.level2;

import java.util.Scanner;

public class FactorsBelowHundredUsingForLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number below 100: ");
        int number = input.nextInt();

        if (number <= 0 || number >= 100) {
            System.out.println("Enter a number between 1 and 99.");
        } else {
            System.out.println("Factors of " + number + ":");

            for (int i = 100; i >= 1; i--) {
                if (number % i == 0) {
                    System.out.println(i);
                    continue;
                }
            }
        }

        input.close();
    }
}