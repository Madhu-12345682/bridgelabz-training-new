package com.capgemini.training.features.methods.level3;

public class EmployeeBonus {
    static int[][] generateEmployeeData() {
        int[][] employees = new int[10][2];

        for (int i = 0; i < 10; i++) {
            employees[i][0] = (int)(Math.random() * 90000) + 10000;
            employees[i][1] = (int)(Math.random() * 11);
        }
        return employees;
    }

    static double[][] calculateBonus(int[][] employees) {
        double[][] result = new double[10][2];

        for (int i = 0; i < 10; i++) {
            double rate = employees[i][1] > 5 ? 0.05 : 0.02;
            result[i][0] = employees[i][0] * rate;
            result[i][1] = employees[i][0] + result[i][0];
        }
        return result;
    }

    static void displayDetails(int[][] employees, double[][] result) {
        double oldTotal = 0;
        double newTotal = 0;
        double bonusTotal = 0;

        System.out.println("Employee\tOld Salary\tYears\tBonus\tNew Salary");

        for (int i = 0; i < 10; i++) {
            System.out.printf("%d\t\t%d\t\t%d\t%.2f\t%.2f%n",
                    i + 1, employees[i][0], employees[i][1],
                    result[i][0], result[i][1]);

            oldTotal += employees[i][0];
            bonusTotal += result[i][0];
            newTotal += result[i][1];
        }

        System.out.println("Total Old Salary: " + oldTotal);
        System.out.println("Total Bonus: " + bonusTotal);
        System.out.println("Total New Salary: " + newTotal);
    }

    public static void main(String[] args) {
        int[][] employees = generateEmployeeData();
        double[][] result = calculateBonus(employees);
        displayDetails(employees, result);
    }
}
