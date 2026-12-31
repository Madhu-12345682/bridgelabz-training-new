package com.capgemini.training.features.strings.level2;

import java.util.Scanner;

public class WordLengthTable {
    static String[] splitWords(String text) {
        String[] temporary = new String[text.length() + 1];
        int count = 0;
        String word = "";

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch != ' ') {
                word += ch;
            } else if (!word.isEmpty()) {
                temporary[count++] = word;
                word = "";
            }
        }

        if (!word.isEmpty()) temporary[count++] = word;

        String[] words = new String[count];
        for (int i = 0; i < count; i++) words[i] = temporary[i];
        return words;
    }

    static int findLength(String word) {
        int count = 0;
        for (int i = 0; ; i++) {
            try {
                word.charAt(i);
                count++;
            } catch (StringIndexOutOfBoundsException e) {
                break;
            }
        }
        return count;
    }

    static String[][] getWordLengths(String[] words) {
        String[][] result = new String[words.length][2];

        for (int i = 0; i < words.length; i++) {
            result[i][0] = words[i];
            result[i][1] = String.valueOf(findLength(words[i]));
        }
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter complete text: ");
        String text = sc.nextLine();

        String[] words = splitWords(text);
        String[][] result = getWordLengths(words);

        System.out.println("Word\t\tLength");
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t\t" + Integer.parseInt(result[i][1]));
        }
    }
}
