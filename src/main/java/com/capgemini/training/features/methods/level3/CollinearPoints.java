package com.capgemini.training.features.methods.level3;

import java.util.Scanner;

public class CollinearPoints {
    static boolean checkSlope(double x1, double y1, double x2, double y2, double x3, double y3) {
        double area = x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2);
        return Math.abs(area) < 0.000001;
    }

    static boolean checkArea(double x1, double y1, double x2, double y2, double x3, double y3) {
        double area = Math.abs(x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2)) / 2;
        return area == 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x1 and y1: ");
        double x1 = sc.nextDouble();
        double y1 = sc.nextDouble();

        System.out.print("Enter x2 and y2: ");
        double x2 = sc.nextDouble();
        double y2 = sc.nextDouble();

        System.out.print("Enter x3 and y3: ");
        double x3 = sc.nextDouble();
        double y3 = sc.nextDouble();

        System.out.println("Using Slope Formula: " + checkSlope(x1, y1, x2, y2, x3, y3));
        System.out.println("Using Area Formula: " + checkArea(x1, y1, x2, y2, x3, y3));
    }
}
