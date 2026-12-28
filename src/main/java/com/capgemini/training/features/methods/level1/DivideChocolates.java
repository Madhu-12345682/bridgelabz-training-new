package com.capgemini.training.features.methods.level1;
import java.util.Scanner;
public class DivideChocolates {
    public static void divideChocolates(int chocolates, int children) {
        if (children <= 0 || chocolates < 0) {
            System.out.println("Enter valid values.");
        } else {
            int eachChildGets = chocolates / children;
            int remaining = chocolates % children;
            System.out.println("Each child gets = " + eachChildGets);
            System.out.println("Remaining chocolates = " + remaining);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of chocolates: ");
        int chocolates = sc.nextInt();
        System.out.print("Enter number of children: ");
        int children = sc.nextInt();
        divideChocolates(chocolates, children);
        sc.close();
    }
}
