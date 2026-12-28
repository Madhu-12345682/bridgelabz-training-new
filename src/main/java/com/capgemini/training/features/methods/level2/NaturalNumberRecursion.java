package com.capgemini.training.features.methods.level2;
import java.util.Scanner;
public class NaturalNumberRecursion {
    public static int findSumUsingRecursion(int number) {
        if (number == 1) return 1;
        return number + findSumUsingRecursion(number - 1);
    }
    public static int findSumUsingFormula(int number) {
        return number * (number + 1) / 2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a natural number: ");
        int number = sc.nextInt();
        if (number < 1) {
            System.out.println("Enter a natural number.");
        } else {
            int recursiveSum = findSumUsingRecursion(number);
            int formulaSum = findSumUsingFormula(number);
            System.out.println("Sum using recursion = " + recursiveSum);
            System.out.println("Sum using formula = " + formulaSum);
            if (recursiveSum == formulaSum) {
                System.out.println("Both results are equal.");
            } else {
                System.out.println("Results are not equal.");
            }
        }
        sc.close();
    }
}
