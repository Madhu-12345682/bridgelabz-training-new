package com.capgemini.training.features.methods.level3;
import java.util.Scanner;
public class NumberCheckerDigits {
    public static int countDigits(int number) {
        return String.valueOf(number).length();
    }
    public static int[] storeDigits(int number) {
        String value = String.valueOf(number);
        int[] digits = new int[value.length()];
        for (int i = 0; i < value.length(); i++)
            digits[i] = value.charAt(i) - '0';
        return digits;
    }
    public static boolean isDuck(int[] digits) {
        for (int i = 0; i < digits.length; i++)
            if (digits[i] == 0) return true;
        return false;
    }
    public static boolean isArmstrong(int number, int[] digits) {
        int sum = 0;
        for (int i = 0; i < digits.length; i++)
            sum += (int)Math.pow(digits[i], digits.length);
        return sum == number;
    }
    public static int[] findLargestTwo(int[] digits) {
        int largest = Integer.MIN_VALUE, second = Integer.MIN_VALUE;
        for (int i = 0; i < digits.length; i++) {
            if (digits[i] > largest) {
                second = largest;
                largest = digits[i];
            } else if (digits[i] > second) second = digits[i];
        }
        return new int[]{largest, second};
    }
    public static int[] findSmallestTwo(int[] digits) {
        int smallest = Integer.MAX_VALUE, second = Integer.MAX_VALUE;
        for (int i = 0; i < digits.length; i++) {
            if (digits[i] < smallest) {
                second = smallest;
                smallest = digits[i];
            } else if (digits[i] < second) second = digits[i];
        }
        return new int[]{smallest, second};
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = sc.nextInt();
        if (number < 0) {
            System.out.println("Enter a positive number.");
        } else {
            int[] digits = storeDigits(number);
            int[] largest = findLargestTwo(digits);
            int[] smallest = findSmallestTwo(digits);
            System.out.println("Number of digits = " + countDigits(number));
            System.out.println("Duck number = " + isDuck(digits));
            System.out.println("Armstrong number = " + isArmstrong(number, digits));
            System.out.println("Largest digit = " + largest[0]);
            System.out.println("Second largest digit = " + largest[1]);
            System.out.println("Smallest digit = " + smallest[0]);
            System.out.println("Second smallest digit = " + smallest[1]);
        }
        sc.close();
    }
}
