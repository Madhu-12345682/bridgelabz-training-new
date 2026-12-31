package com.capgemini.training.features.strings.level2;

import java.util.Scanner;

public class StringWordSplit {
    static int findLength(String text) {
        int count = 0;
        try {
            while (true) {
                text.charAt(count);
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
            return count;
        }
    }

    static String[] splitWords(String text) {
        int length = findLength(text);
        int count = 1;

        for (int i = 0; i < length; i++) {
            if (text.charAt(i) == ' ') count++;
        }

        String[] words = new String[count];
        int start = 0;
        int index = 0;

        for (int i = 0; i <= length; i++) {
            if (i == length || text.charAt(i) == ' ') {
                String word = "";
                for (int j = start; j < i; j++) {
                    word += text.charAt(j);
                }
                if (!word.isEmpty()) words[index++] = word;
                start = i + 1;
            }
        }

        String[] result = new String[index];
        for (int i = 0; i < index; i++) result[i] = words[i];
        return result;
    }

    static boolean compareArrays(String[] first, String[] second) {
        if (first.length != second.length) return false;
        for (int i = 0; i < first.length; i++) {
            if (!first[i].equals(second[i])) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter complete text: ");
        String text = sc.nextLine();

        String[] userWords = splitWords(text);
        String[] builtInWords = text.trim().split("\\s+");

        System.out.println("User-defined words:");
        for (String word : userWords) System.out.println(word);

        System.out.println("Built-in words:");
        for (String word : builtInWords) System.out.println(word);

        System.out.println("Both results are same: " + compareArrays(userWords, builtInWords));
    }
}
