package com.capgemini.training.features.strings.level1;

import java.util.Scanner;

public class CharacterArrayComparison {
    static char[] getCharacters(String text) {
        char[] characters = new char[text.length()];
        for (int i = 0; i < text.length(); i++) {
            characters[i] = text.charAt(i);
        }
        return characters;
    }

    static boolean compareArrays(char[] first, char[] second) {
        if (first.length != second.length) return false;
        for (int i = 0; i < first.length; i++) {
            if (first[i] != second[i]) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String text = sc.next();

        char[] userArray = getCharacters(text);
        char[] builtInArray = text.toCharArray();

        System.out.println("Using user-defined method:");
        System.out.println(userArray);
        System.out.println("Using toCharArray():");
        System.out.println(builtInArray);
        System.out.println("Both arrays are same: " + compareArrays(userArray, builtInArray));
    }
}
