package com.capgemini.training.features.strings.level3;

import java.util.Scanner;

public class CharacterFrequencyUnique {
    static char[] uniqueCharacters(String text) {
        char[] temporary = new char[text.length()];
        int count = 0;

        for (int i = 0; i < text.length(); i++) {
            boolean unique = true;

            for (int j = 0; j < count; j++) {
                if (text.charAt(i) == temporary[j]) {
                    unique = false;
                    break;
                }
            }

            if (unique) temporary[count++] = text.charAt(i);
        }

        char[] result = new char[count];
        for (int i = 0; i < count; i++) result[i] = temporary[i];

        return result;
    }

    static String[][] findFrequency(String text) {
        char[] unique = uniqueCharacters(text);
        String[][] result = new String[unique.length][2];

        for (int i = 0; i < unique.length; i++) {
            int count = 0;

            for (int j = 0; j < text.length(); j++) {
                if (unique[i] == text.charAt(j)) count++;
            }

            result[i][0] = String.valueOf(unique[i]);
            result[i][1] = String.valueOf(count);
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        String[][] result = findFrequency(text);

        System.out.println("Character\tFrequency");
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t\t" + result[i][1]);
        }
    }
}
