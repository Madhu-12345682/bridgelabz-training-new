
package com.capgemini.training.features.controlflow.level3;

import java.util.Scanner;

public class StudentGrade {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Physics marks: ");
        double physics = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = input.nextDouble();

        System.out.print("Enter Maths marks: ");
        double maths = input.nextDouble();

        double average = (physics + chemistry + maths) / 3;

        System.out.println("Average Mark: " + average);

        if (average >= 80) {
            System.out.println("Grade: A");
            System.out.println("Remarks: Level 4");
        } else if (average >= 70) {
            System.out.println("Grade: B");
            System.out.println("Remarks: Level 3");
        } else if (average >= 60) {
            System.out.println("Grade: C");
            System.out.println("Remarks: Level 2");
        } else if (average >= 50) {
            System.out.println("Grade: D");
            System.out.println("Remarks: Level 1");
        } else if (average >= 40) {
            System.out.println("Grade: E");
            System.out.println("Remarks: Level 1-");
        } else {
            System.out.println("Grade: R");
            System.out.println("Remarks: Remedial standards");
        }

        input.close();
    }
}
