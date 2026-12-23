package com.capgemini.training.features.controlflow.level1;

import java.util.Scanner;

public class SumNaturalNumbersFor {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        if (number > 0) {
            long sum = 0;

            for (int i = 1; i <= number; i++) {
                sum += i;
            }

            long formulaSum = (long) number * (number + 1) / 2;

            System.out.println("Sum using for loop: " + sum);
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Are both results equal? " +
                    (sum == formulaSum));
        } else {
            System.out.println("Please enter a positive natural number.");
        }

        input.close();
    }
}