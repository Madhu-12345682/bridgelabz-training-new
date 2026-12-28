package com.capgemini.training.features.methods.level3;
import java.util.Scanner;
public class NumberCheckerTypes {
    public static boolean isPrime(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= number / 2; i++)
            if (number % i == 0) return false;
        return true;
    }
    public static int sumDigits(int number) {
        int sum = 0;
        while (number > 0) {
            sum += number % 10;
            number /= 10;
        }
        return sum;
    }
    public static boolean isNeon(int number) {
        return sumDigits(number * number) == number;
    }
    public static boolean isSpy(int number) {
        int sum = 0, product = 1;
        if (number == 0) return true;
        while (number > 0) {
            int digit = number % 10;
            sum += digit;
            product *= digit;
            number /= 10;
        }
        return sum == product;
    }
    public static boolean isAutomorphic(int number) {
        int square = number * number;
        int temp = number, divisor = 1;
        while (temp > 0) {
            divisor *= 10;
            temp /= 10;
        }
        return square % divisor == number;
    }
    public static boolean isBuzz(int number) {
        return number % 7 == 0 || number % 10 == 7;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a non-negative number: ");
        int number = sc.nextInt();
        if (number < 0) {
            System.out.println("Enter a non-negative number.");
        } else {
            System.out.println("Prime number = " + isPrime(number));
            System.out.println("Neon number = " + isNeon(number));
            System.out.println("Spy number = " + isSpy(number));
            System.out.println("Automorphic number = " + isAutomorphic(number));
            System.out.println("Buzz number = " + isBuzz(number));
        }
        sc.close();
    }
}
