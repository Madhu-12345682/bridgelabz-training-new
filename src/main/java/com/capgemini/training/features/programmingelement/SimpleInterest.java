package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        // Declaring variables
        double principal;
        double rate;
        double time;

        // Getting user input
        System.out.print("Enter principal amount: ");
        principal = input.nextDouble();
        System.out.print("Enter rate of interest: ");
        rate = input.nextDouble();
        System.out.print("Enter time in years: ");
        time = input.nextDouble();

        // Calculating simple interest
        double simpleInterest = (principal * rate * time) / 100;

        // Displaying result
        System.out.println("The Simple Interest is " + simpleInterest + " for Principal " + principal + ", Rate of Interest " + rate + " and Time " + time);

        input.close();
    }
}