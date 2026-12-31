package com.capgemini.training.features.strings.level1;

import java.util.Scanner;

public class IllegalArgumentExceptionDemo {
    static void generateException(String text) {
        System.out.println(text.substring(4, 2));
    }

    static void handleException(String text) {
        try {
            System.out.println(text.substring(4, 2));
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("Invalid substring indexes handled.");
        } catch (IllegalArgumentException e) {
            System.out.println("IllegalArgumentException handled.");
        } catch (RuntimeException e) {
            System.out.println("RuntimeException handled.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string with at least 5 characters: ");
        String text = sc.next();

        if (text.length() < 5) {
            System.out.println("Please enter at least 5 characters.");
            return;
        }

        try {
            generateException(text);
        } catch (RuntimeException e) {
            System.out.println("Runtime exception generated.");
        }
        handleException(text);
    }
}
