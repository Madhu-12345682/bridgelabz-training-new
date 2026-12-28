package com.capgemini.training.features.controlflow.level1;

import java.util.Scanner;

public class FirstSmallest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        boolean result = number1 < number2 && number1 < number3;

        System.out.println("Is the first number the smallest? " + result);

        input.close();
    }
}