package com.capgemini.training.features.controlflow.level1;

import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a non-negative integer: ");
        int number = input.nextInt();

        if (number >= 0 && number <= 20) {
            long factorial = 1;
            int i = 1;

            while (i <= number) {
                factorial *= i;
                i++;
            }

            System.out.println("Factorial of " + number +
                    " is " + factorial);
        } else {
            System.out.println("Enter a number between 0 and 20.");
        }

        input.close();
    }
}