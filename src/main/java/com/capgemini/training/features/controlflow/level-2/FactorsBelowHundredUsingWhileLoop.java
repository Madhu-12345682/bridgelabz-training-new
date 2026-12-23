package com.capgemini.training.features.controlflow.level2;

import java.util.Scanner;

public class FactorsBelowHundredUsingWhileLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number below 100: ");
        int number = input.nextInt();

        if (number <= 0 || number >= 100) {
            System.out.println("Enter a number between 1 and 99.");
        } else {
            int counter = 100;

            System.out.println("Factors of " + number + ":");

            while (counter >= 1) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }

                counter--;
            }
        }

        input.close();
    }
}