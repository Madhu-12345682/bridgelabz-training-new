package com.capgemini.training.features.controlflow.level2;

import java.util.Scanner;

public class FactorsUsingWhileLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        if (number <= 0) {
            System.out.println("Invalid number.");
        } else {
            int i = 1;

            System.out.println("Factors of " + number + ":");

            while (i <= number) {
                if (number % i == 0) {
                    System.out.println(i);
                }

                i++;
            }
        }

        input.close();
    }
}