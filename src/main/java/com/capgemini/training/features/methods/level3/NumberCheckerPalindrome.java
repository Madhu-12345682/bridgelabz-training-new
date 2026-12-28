package com.capgemini.training.features.methods.level3;
import java.util.Scanner;
public class NumberCheckerPalindrome {
    public static int[] storeDigits(int number) {
        String value = String.valueOf(number);
        int[] digits = new int[value.length()];
        for (int i = 0; i < value.length(); i++)
            digits[i] = value.charAt(i) - '0';
        return digits;
    }
    public static int[] reverseDigits(int[] digits) {
        int[] reverse = new int[digits.length];
        for (int i = 0; i < digits.length; i++)
            reverse[i] = digits[digits.length - 1 - i];
        return reverse;
    }
    public static boolean compareArrays(int[] first, int[] second) {
        if (first.length != second.length) return false;
        for (int i = 0; i < first.length; i++)
            if (first[i] != second[i]) return false;
        return true;
    }
    public static boolean isDuck(int[] digits) {
        for (int i = 0; i < digits.length; i++)
            if (digits[i] == 0) return true;
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();
        if (number < 0) {
            System.out.println("Enter a positive number.");
        } else {
            int[] digits = storeDigits(number);
            int[] reverse = reverseDigits(digits);
            System.out.println("Palindrome number = " + compareArrays(digits, reverse));
            System.out.println("Duck number = " + isDuck(digits));
        }
        sc.close();
    }
}
