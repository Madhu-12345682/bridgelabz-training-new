package com.capgemini.training.features.strings.level3;

import java.util.Scanner;

public class BMICalculator {
    static String[][] calculateBMI(double[][] persons) {
        String[][] result = new String[persons.length][4];

        for (int i = 0; i < persons.length; i++) {
            double weight = persons[i][0];
            double height = persons[i][1] / 100.0;
            double bmi = weight / (height * height);
            String status;

            if (bmi <= 18.4) status = "Underweight";
            else if (bmi <= 24.9) status = "Normal";
            else if (bmi <= 39.9) status = "Overweight";
            else status = "Obese";

            result[i][0] = String.valueOf(persons[i][1]);
            result[i][1] = String.valueOf(weight);
            result[i][2] = String.format("%.2f", bmi);
            result[i][3] = status;
        }
        return result;
    }

    static void display(String[][] result) {
        System.out.println("Person\tHeight(cm)\tWeight(kg)\tBMI\t\tStatus");
        for (int i = 0; i < result.length; i++) {
            System.out.println((i + 1) + "\t" + result[i][0] + "\t\t" +
                    result[i][1] + "\t\t" + result[i][2] + "\t" + result[i][3]);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] persons = new double[10][2];

        for (int i = 0; i < 10; i++) {
            System.out.println("Person " + (i + 1));
            System.out.print("Enter weight in kg: ");
            persons[i][0] = sc.nextDouble();
            System.out.print("Enter height in cm: ");
            persons[i][1] = sc.nextDouble();
        }

        display(calculateBMI(persons));
    }
}
