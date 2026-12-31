package com.capgemini.training.features.strings.level3;

import java.util.Scanner;

public class StringPalindrome {
    static boolean palindromeUsingLoop(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < end) {
            if (text.charAt(start) != text.charAt(end)) return false;
            start++;
            end--;
        }

        return true;
    }

    static boolean palindromeUsingRecursion(String text, int start, int end) {
        if (start >= end) return true;

        if (text.charAt(start) != text.charAt(end)) return false;

        return palindromeUsingRecursion(text, start + 1, end - 1);
    }

    static char[] reverseString(String text) {
        char[] reverse = new char[text.length()];

        for (int i = 0; i < text.length(); i++) {
            reverse[i] = text.charAt(text.length() - 1 - i);
        }

        return reverse;
    }

    static boolean palindromeUsingArrays(String text) {
        char[] original = text.toCharArray();
        char[] reverse = reverseString(text);

        for (int i = 0; i < original.length; i++) {
            if (original[i] != reverse[i]) return false;
        }

        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.println("Using loop: " + palindromeUsingLoop(text));
        System.out.println("Using recursion: " +
                palindromeUsingRecursion(text, 0, text.length() - 1));
        System.out.println("Using character arrays: " + palindromeUsingArrays(text));
    }
}
