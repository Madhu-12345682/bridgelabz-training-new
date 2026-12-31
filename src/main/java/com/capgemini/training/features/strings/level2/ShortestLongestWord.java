package com.capgemini.training.features.strings.level2;

import java.util.Scanner;

public class ShortestLongestWord {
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

    static int[] findShortestLongest(String[][] words) {
        int shortest = 0;
        int longest = 0;

        for (int i = 1; i < words.length; i++) {
            if (Integer.parseInt(words[i][1]) < Integer.parseInt(words[shortest][1])) {
                shortest = i;
            }
            if (Integer.parseInt(words[i][1]) > Integer.parseInt(words[longest][1])) {
                longest = i;
            }
        }
        return new int[]{shortest, longest};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter complete text: ");
        String text = sc.nextLine();

        String[] words = splitWords(text);
        if (words.length == 0) {
            System.out.println("No words entered.");
            return;
        }

        String[][] result = getWordLengths(words);
        int[] indexes = findShortestLongest(result);

        System.out.println("Shortest Word: " + result[indexes[0]][0]);
        System.out.println("Longest Word: " + result[indexes[1]][0]);
    }
}
