package com.capgemini.training.features.strings.level3;

import java.util.Scanner;

public class UniqueCharacters {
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

    static char[] findUniqueCharacters(String text) {
        int length = findLength(text);
        char[] temporary = new char[length];
        int count = 0;

        for (int i = 0; i < length; i++) {
            boolean unique = true;

            for (int j = 0; j < i; j++) {
                if (text.charAt(i) == text.charAt(j)) {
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

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        char[] result = findUniqueCharacters(text);

        System.out.print("Unique characters: ");
        for (int i = 0; i < result.length; i++) {
            System.out.print(result[i] + " ");
        }
    }
}
