package com.capgemini.training.features.strings.level2;

import java.util.Scanner;

public class StudentVotingEligibility {
    static int[] generateAges(int count) {
        int[] ages = new int[count];

        for (int i = 0; i < count; i++) {
            ages[i] = (int)(Math.random() * 90) + 10;
        }
        return ages;
    }

    static String[][] checkVotingEligibility(int[] ages) {
        String[][] result = new String[ages.length][2];

        for (int i = 0; i < ages.length; i++) {
            result[i][0] = String.valueOf(ages[i]);

            if (ages[i] < 0) {
                result[i][1] = "False";
            } else {
                result[i][1] = ages[i] >= 18 ? "True" : "False";
            }
        }
        return result;
    }

    static void display(String[][] result) {
        System.out.println("Age\tCan Vote");
        for (int i = 0; i < result.length; i++) {
            System.out.println(result[i][0] + "\t" + result[i][1]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int count = sc.nextInt();

        if (count <= 0) {
            System.out.println("Invalid number of students.");
            return;
        }

        int[] ages = generateAges(count);
        display(checkVotingEligibility(ages));
    }
}
