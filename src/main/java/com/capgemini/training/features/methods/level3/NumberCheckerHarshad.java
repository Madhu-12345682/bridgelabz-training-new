package com.capgemini.training.features.methods.level3;
import java.util.Scanner;
public class NumberCheckerHarshad {
    public static int[] storeDigits(int number) {
        String value = String.valueOf(number);
        int[] digits = new int[value.length()];
        for (int i = 0; i < value.length(); i++)
            digits[i] = value.charAt(i) - '0';
        return digits;
    }
    public static int findSum(int[] digits) {
        int sum = 0;
        for (int i = 0; i < digits.length; i++) sum += digits[i];
        return sum;
    }
    public static double findSumOfSquares(int[] digits) {
        double sum = 0;
        for (int i = 0; i < digits.length; i++)
            sum += Math.pow(digits[i], 2);
        return sum;
    }
    public static boolean isHarshad(int number, int[] digits) {
        int sum = findSum(digits);
        return sum != 0 && number % sum == 0;
    }
    public static int[][] findFrequency(int[] digits) {
        int[][] frequency = new int[10][2];
        for (int i = 0; i < 10; i++) frequency[i][0] = i;
        for (int i = 0; i < digits.length; i++) frequency[digits[i]][1]++;
        return frequency;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();
        if (number <= 0) {
            System.out.println("Enter a positive number.");
        } else {
            int[] digits = storeDigits(number);
            System.out.println("Sum of digits = " + findSum(digits));
            System.out.println("Sum of squares = " + findSumOfSquares(digits));
            System.out.println("Harshad number = " + isHarshad(number, digits));
            int[][] frequency = findFrequency(digits);
            System.out.println("Digit\tFrequency");
            for (int i = 0; i < frequency.length; i++)
                if (frequency[i][1] > 0)
                    System.out.println(frequency[i][0] + "\t" + frequency[i][1]);
        }
        sc.close();
    }
}
