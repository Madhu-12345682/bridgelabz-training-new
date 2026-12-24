
package com.capgemini.training.features.arrays.level2;
import java.util.Scanner;
public class ReverseNumber {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();
        if (number < 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }
        int temp = number;
        int count = 0;
        while (temp > 0) {
            count++;
            temp = temp / 10;
        }
        if (count == 0) {
            count = 1;
        }
        int[] digits = new int[count];
        int[] reverse = new int[count];
        for (int i = 0; i < digits.length; i++) {
            digits[i] = number % 10;
            number = number / 10;
        }
        for (int i = 0; i < digits.length; i++) {
            reverse[i] = digits[digits.length - 1 - i];
        }
        System.out.print("Reversed number: ");
        for (int i = 0; i < reverse.length; i++) {
            System.out.print(digits[i]);
        }
        input.close();
    }
}
