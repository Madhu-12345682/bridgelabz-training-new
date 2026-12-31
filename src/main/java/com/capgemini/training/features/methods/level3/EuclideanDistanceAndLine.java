package com.capgemini.training.features.methods.level3;

import java.util.Scanner;

public class EuclideanDistanceAndLine {
    static double findDistance(double x1, double y1, double x2, double y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    }

    static double[] findLine(double x1, double y1, double x2, double y2) {
        double slope = (y2 - y1) / (x2 - x1);
        double intercept = y1 - slope * x1;
        return new double[]{slope, intercept};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1 and y1: ");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        System.out.print("Enter x2 and y2: ");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        System.out.println("Euclidean Distance: " + findDistance(x1, y1, x2, y2));

        if (x1 == x2) {
            System.out.println("Line Equation: x = " + x1);
        } else {
            double[] line = findLine(x1, y1, x2, y2);
            System.out.println("Slope: " + line[0]);
            System.out.println("Y-intercept: " + line[1]);
            System.out.println("Line Equation: y = " + line[0] + "x + " + line[1]);
        }
    }
}
