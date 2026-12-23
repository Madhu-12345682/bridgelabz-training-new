package com.capgemini.training.features.controlflow.level1;

import java.util.Scanner;

public class SumUntilNonPositive {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double total = 0.0;

        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double number = input.nextDouble();

            if (number <= 0) {
                break;
            }

            total += number;
        }

        System.out.println("Total sum: " + total);

        input.close();
    }
}