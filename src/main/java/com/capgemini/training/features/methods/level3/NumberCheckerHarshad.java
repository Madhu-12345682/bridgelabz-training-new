package com.capgemini.training.features.methods.level3;

import java.util.Scanner;

public class NumberCheckerHarshad {
    static int countDigits(int number) {
        number = Math.abs(number);
        if (number == 0) return 1;
        int count = 0;
        while (number > 0) {
            count++;
            number /= 10;
        }
        return count;
    }

    static int[] getDigits(int number) {
        number = Math.abs(number);
        int[] digits = new int[countDigits(number)];
        for (int i = digits.length - 1; i >= 0; i--) {
            digits[i] = number % 10;
            number /= 10;
        }
        return digits;
    }

    static int findSum(int[] digits) {
        int sum = 0;
        for (int digit : digits) sum += digit;
        return sum;
    }

    static int findSquareSum(int[] digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += (int)Math.pow(digit, 2);
        }
        return sum;
    }

    static boolean isHarshad(int number, int[] digits) {
        int sum = findSum(digits);
        return sum != 0 && number % sum == 0;
    }

    static int[][] findFrequency(int[] digits) {
        int[][] frequency = new int[10][2];
        for (int i = 0; i < 10; i++) frequency[i][0] = i;
        for (int digit : digits) frequency[digit][1]++;
        return frequency;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = sc.nextInt();
        int[] digits = getDigits(number);

        System.out.println("Sum of Digits: " + findSum(digits));
        System.out.println("Sum of Squares: " + findSquareSum(digits));
        System.out.println("Harshad Number: " + isHarshad(number, digits));

        int[][] frequency = findFrequency(digits);
        System.out.println("Digit\tFrequency");
        for (int i = 0; i < 10; i++) {
            if (frequency[i][1] > 0) {
                System.out.println(frequency[i][0] + "\t" + frequency[i][1]);
            }
        }
    }
}
