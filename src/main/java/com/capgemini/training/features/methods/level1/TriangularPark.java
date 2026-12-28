package com.capgemini.training.features.methods.level1;
import java.util.Scanner;
public class TriangularPark {
    public static int calculateRounds(double side1, double side2, double side3) {
        double perimeter = side1 + side2 + side3;
        return (int) Math.ceil(5000 / perimeter);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first side: ");
        double side1 = sc.nextDouble();
        System.out.print("Enter second side: ");
        double side2 = sc.nextDouble();
        System.out.print("Enter third side: ");
        double side3 = sc.nextDouble();
        if (side1 <= 0 || side2 <= 0 || side3 <= 0) {
            System.out.println("Sides must be greater than zero.");
        } else {
            System.out.println("Number of rounds = " + calculateRounds(side1, side2, side3));
        }
        sc.close();
    }
}
