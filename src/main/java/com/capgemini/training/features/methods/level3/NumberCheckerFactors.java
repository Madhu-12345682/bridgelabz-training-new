package com.capgemini.training.features.methods.level3;

import java.util.Scanner;

public class NumberCheckerFactors {
    static int[] findFactors(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) count++;
        }

        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++) {
            if (number % i == 0) {
                factors[index] = i;
                index++;
            }
        }
        return factors;
    }

    static int findGreatestFactor(int[] factors) {
        return factors[factors.length - 1];
    }

    static int findSum(int[] factors) {
        int sum = 0;
        for (int i = 0; i < factors.length - 1; i++) {
            sum += factors[i];
        }
        return sum;
    }

    static long findProduct(int[] factors) {
        long product = 1;
        for (int factor : factors) product *= factor;
        return product;
    }

    static double findCubeProduct(int[] factors) {
        double product = 1;
        for (int factor : factors) {
            product *= Math.pow(factor, 3);
        }
        return product;
    }

    static boolean isPerfect(int number, int sum) {
        return sum == number;
    }

    static boolean isAbundant(int number, int sum) {
        return sum > number;
    }

    static boolean isDeficient(int number, int sum) {
        return sum < number;
    }

    static int factorial(int number) {
        int result = 1;
        for (int i = 1; i <= number; i++) result *= i;
        return result;
    }

    static boolean isStrong(int number) {
        int temp = number;
        int sum = 0;
        while (temp > 0) {
            sum += factorial(temp % 10);
            temp /= 10;
        }
        return sum == number;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();

        if (number <= 0) {
            System.out.println("Enter a positive number.");
            return;
        }

        int[] factors = findFactors(number);
        int sum = findSum(factors);

        System.out.print("Factors: ");
        for (int factor : factors) System.out.print(factor + " ");

        System.out.println("\nGreatest Factor: " + findGreatestFactor(factors));
        System.out.println("Sum of Proper Factors: " + sum);
        System.out.println("Product of Factors: " + findProduct(factors));
        System.out.println("Product of Cubes of Factors: " + findCubeProduct(factors));
        System.out.println("Perfect Number: " + isPerfect(number, sum));
        System.out.println("Abundant Number: " + isAbundant(number, sum));
        System.out.println("Deficient Number: " + isDeficient(number, sum));
        System.out.println("Strong Number: " + isStrong(number));
    }
}
