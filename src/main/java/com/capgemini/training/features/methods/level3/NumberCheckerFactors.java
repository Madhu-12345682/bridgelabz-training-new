package com.capgemini.training.features.methods.level3;
import java.util.Scanner;
public class NumberCheckerFactors {
    public static int[] findFactors(int number) {
        int count = 0;
        for (int i = 1; i <= number; i++)
            if (number % i == 0) count++;
        int[] factors = new int[count];
        int index = 0;
        for (int i = 1; i <= number; i++)
            if (number % i == 0) factors[index++] = i;
        return factors;
    }
    public static int findGreatestFactor(int[] factors) {
        return factors[factors.length - 1];
    }
    public static int findSum(int[] factors) {
        int sum = 0;
        for (int i = 0; i < factors.length; i++) sum += factors[i];
        return sum;
    }
    public static long findProduct(int[] factors) {
        long product = 1;
        for (int i = 0; i < factors.length; i++) product *= factors[i];
        return product;
    }
    public static double findProductOfCubes(int[] factors) {
        double product = 1;
        for (int i = 0; i < factors.length; i++)
            product *= Math.pow(factors[i], 3);
        return product;
    }
    public static int findProperFactorSum(int[] factors) {
        int sum = 0;
        for (int i = 0; i < factors.length - 1; i++) sum += factors[i];
        return sum;
    }
    public static int factorial(int number) {
        int result = 1;
        for (int i = 1; i <= number; i++) result *= i;
        return result;
    }
    public static boolean isStrong(int number) {
        int temp = number, sum = 0;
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
        } else {
            int[] factors = findFactors(number);
            System.out.print("Factors: ");
            for (int i = 0; i < factors.length; i++) System.out.print(factors[i] + " ");
            int properSum = findProperFactorSum(factors);
            System.out.println("\nGreatest factor = " + findGreatestFactor(factors));
            System.out.println("Sum of factors = " + findSum(factors));
            System.out.println("Product of factors = " + findProduct(factors));
            System.out.println("Product of cubes = " + findProductOfCubes(factors));
            System.out.println("Perfect number = " + (properSum == number));
            System.out.println("Abundant number = " + (properSum > number));
            System.out.println("Deficient number = " + (properSum < number));
            System.out.println("Strong number = " + isStrong(number));
        }
        sc.close();
    }
}
