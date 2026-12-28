package com.capgemini.training.features.methods.level2;
import java.util.Scanner;
public class BMI {
    public static double[][] calculateBMI(double[][] people) {
        for (int i = 0; i < people.length; i++) {
            double heightInMeters = people[i][1] / 100;
            people[i][2] = people[i][0] / (heightInMeters * heightInMeters);
        }
        return people;
    }
    public static String[] findBMIStatus(double[][] people) {
        String[] status = new String[people.length];
        for (int i = 0; i < people.length; i++) {
            double bmi = people[i][2];
            if (bmi <= 18.4) {
                status[i] = "Underweight";
            } else if (bmi <= 24.9) {
                status[i] = "Normal";
            } else if (bmi <= 39.9) {
                status[i] = "Overweight";
            } else {
                status[i] = "Obese";
            }
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[][] people = new double[10][3];
        for (int i = 0; i < people.length; i++) {
            System.out.print("Enter weight in kg for person " + (i + 1) + ": ");
            people[i][0] = sc.nextDouble();
            System.out.print("Enter height in cm for person " + (i + 1) + ": ");
            people[i][1] = sc.nextDouble();
        }
        calculateBMI(people);
        String[] status = findBMIStatus(people);
        for (int i = 0; i < people.length; i++) {
            System.out.println("Person " + (i + 1));
            System.out.println("Weight = " + people[i][0] + " kg");
            System.out.println("Height = " + people[i][1] + " cm");
            System.out.println("BMI = " + people[i][2]);
            System.out.println("Status = " + status[i]);
        }
        sc.close();
    }
}
