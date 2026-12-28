package com.capgemini.training.features.methods.level1;
import java.util.Scanner;
public class NaturalNumberSum {
    public static int calculateSum(int number) {
        int sum = 0;
        for (int i = 1; i <= number; i++) {
            sum = sum + i;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();
        if (number < 1) {
            System.out.println("Please enter a positive number.");
        } else {
            System.out.println("Sum = " + calculateSum(number));
        }
        sc.close();
    }
}
