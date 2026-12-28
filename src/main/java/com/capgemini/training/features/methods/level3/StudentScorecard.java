package com.capgemini.training.features.methods.level3;
import java.util.Scanner;
public class StudentScorecard {
    public static int[][] generateMarks(int students) {
        int[][] marks = new int[students][3];
        for (int i = 0; i < students; i++)
            for (int j = 0; j < 3; j++) marks[i][j] = (int)(Math.random() * 100);
        return marks;
    }
    public static double[][] calculateResults(int[][] marks) {
        double[][] result = new double[marks.length][3];
        for (int i = 0; i < marks.length; i++) {
            double total = marks[i][0] + marks[i][1] + marks[i][2];
            result[i][0] = total;
            result[i][1] = Math.round(total / 3 * 100.0) / 100.0;
            result[i][2] = Math.round(total / 3 * 100.0) / 100.0;
        }
        return result;
    }
    public static String getGrade(double percentage) {
        if (percentage >= 80) return "A";
        if (percentage >= 70) return "B";
        if (percentage >= 60) return "C";
        if (percentage >= 50) return "D";
        if (percentage >= 40) return "E";
        return "R";
    }
    public static void displayScorecard(int[][] marks, double[][] results) {
        System.out.println("Student\tPhysics\tChemistry\tMaths\tTotal\tAverage\tPercent\tGrade");
        for (int i = 0; i < marks.length; i++) {
            double percentage = results[i][0] / 300 * 100;
            System.out.printf("%d\t%d\t%d\t\t%d\t%.0f\t%.2f\t%.2f%%\t%s%n",
                    i + 1, marks[i][0], marks[i][1], marks[i][2],
                    results[i][0], results[i][1], percentage, getGrade(percentage));
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of students: ");
        int count = sc.nextInt();
        if (count <= 0) System.out.println("Enter a positive number.");
        else {
            int[][] marks = generateMarks(count);
            double[][] results = calculateResults(marks);
            displayScorecard(marks, results);
        }
        sc.close();
    }
}
