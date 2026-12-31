package com.capgemini.training.features.strings.level1;

import java.util.Scanner;

public class LowercaseConversion {
    static String convertToLowercase(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                ch = (char)(ch + 32);
            }
            result += ch;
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
        System.out.print("Enter complete text: ");
        String text = sc.nextLine();

        String userResult = convertToLowercase(text);
        String builtInResult = text.toLowerCase();

        System.out.println("Using charAt(): " + userResult);
        System.out.println("Using toLowerCase(): " + builtInResult);
        System.out.println("Both results are same: " + compareStrings(userResult, builtInResult));
    }
}
