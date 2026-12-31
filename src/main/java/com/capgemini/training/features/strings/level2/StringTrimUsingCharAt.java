package com.capgemini.training.features.strings.level2;

import java.util.Scanner;

public class StringTrimUsingCharAt {
    static int[] findTrimIndexes(String text) {
        int start = 0;
        int end = text.length() - 1;

        while (start < text.length() && text.charAt(start) == ' ') start++;
        while (end >= start && text.charAt(end) == ' ') end--;

        return new int[]{start, end + 1};
    }

    static String createSubstring(String text, int start, int end) {
        String result = "";
        for (int i = start; i < end; i++) {
            result += text.charAt(i);
        }
        return result;
    }

    static boolean compareStrings(String first, String second) {
        if (first.length() != second.length()) return false;
        for (int i = 0; i < first.length(); i++) {
            if (first.charAt(i) != second.charAt(i)) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter text with spaces: ");
        String text = sc.nextLine();

        int[] indexes = findTrimIndexes(text);
        String userResult = createSubstring(text, indexes[0], indexes[1]);
        String builtInResult = text.trim();

        System.out.println("Using charAt(): " + userResult);
        System.out.println("Using trim(): " + builtInResult);
        System.out.println("Both results are same: " + compareStrings(userResult, builtInResult));
    }
}
