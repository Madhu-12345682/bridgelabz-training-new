package com.capgemini.training.features.arrays.level1;
import java.util.Scanner;
public class ArraySum {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double[] numbers = new double[10];
        double total = 0.0;
        int index = 0;
        while (true) {
            if (index == numbers.length) {
                break;
            }
            System.out.print("Enter a number: ");
            double number = input.nextDouble();
            if (number <= 0) {
                break;
            }
            numbers[index] = number;
            index++;
        }
        for (int i = 0; i < index; i++) {
            total += numbers[i];
        }
        System.out.println("Entered numbers:");
        for (int i = 0; i < index; i++) {
            System.out.println(numbers[i]);
        }
        System.out.println("Total sum: " + total);
        input.close();
    }
}