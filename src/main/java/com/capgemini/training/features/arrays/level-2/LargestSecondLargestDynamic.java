
package com.capgemini.training.features.arrays.level2;
import java.util.Scanner;
public class LargestSecondLargestDynamic {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a positive number: ");
        long number = input.nextLong();
        if (number < 0) {
            System.out.println("Invalid number.");
            input.close();
            return;
        }
        int maxDigit = 10;
        long[] digits = new long[maxDigit];
        int index = 0;
        while (number > 0) {
            if (index == maxDigit) {
                maxDigit += 10;
                long[] temp = new long[maxDigit];
                for (int i = 0; i < digits.length; i++) {
                    temp[i] = digits[i];
                }
                digits = temp;
            }
            digits[index] = number % 10;
            number = number / 10;
            index++;
        }
        if (index == 0) {
            System.out.println("Largest digit: 0");
            System.out.println("Second largest digit not available.");
            input.close();
            return;
        }
        long largest = -1;
        long secondLargest = -1;
        for (int i = 0; i < index; i++) {
            if (digits[i] > largest) {
                secondLargest = largest;
                largest = digits[i];
            } else if (digits[i] > secondLargest && digits[i] < largest) {
                secondLargest = digits[i];
            }
        }
        System.out.println("Largest digit: " + largest);
        if (secondLargest == -1) {
            System.out.println("Second largest digit not available.");
        } else {
            System.out.println("Second largest digit: " + secondLargest);
        }
        input.close();
    }
}
