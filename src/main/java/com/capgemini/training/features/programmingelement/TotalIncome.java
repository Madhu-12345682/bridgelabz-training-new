package com.capgemini.training.features.programmingelement;
import java.util.Scanner;
class TotalIncome {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Declaring variables
        double salary;
        double bonus;

        // Getting user input
        System.out.print("Enter salary: ");
        salary = input.nextDouble();
        System.out.print("Enter bonus: ");
        bonus = input.nextDouble();
        // Calculating total income
        double totalIncome = salary + bonus;
        // Displaying result
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus + ". Hence Total Income is INR " + totalIncome);

        input.close();
    }
}