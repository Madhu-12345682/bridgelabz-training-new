package com.capgemini.training.features.methods.level3;
import java.util.Scanner;
public class CollinearPoints {
    public static boolean areCollinearBySlope(double x1, double y1, double x2, double y2,
                                               double x3, double y3) {
        return (x2 - x1) * (y3 - y1) == (y2 - y1) * (x3 - x1);
    }
    public static double findTriangleArea(double x1, double y1, double x2, double y2,
                                          double x3, double y3) {
        return Math.abs(0.5 * (x1 * (y2 - y3) + x2 * (y3 - y1) + x3 * (y1 - y2)));
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter x1 y1 x2 y2 x3 y3: ");
        double x1 = sc.nextDouble(), y1 = sc.nextDouble();
        double x2 = sc.nextDouble(), y2 = sc.nextDouble();
        double x3 = sc.nextDouble(), y3 = sc.nextDouble();
        double area = findTriangleArea(x1, y1, x2, y2, x3, y3);
        System.out.println("Collinear by slope method = " +
                areCollinearBySlope(x1, y1, x2, y2, x3, y3));
        System.out.println("Triangle area = " + area);
        System.out.println("Collinear by area method = " + (area == 0));
        sc.close();
    }
}
