package com.capgemini.training.features.methods.level3;
public class EmployeeBonus {
    public static double[][] generateEmployeeData(int size) {
        double[][] data = new double[size][2];
        for (int i = 0; i < size; i++) {
            data[i][0] = (int)(Math.random() * 90000) + 10000;
            data[i][1] = (int)(Math.random() * 11);
        }
        return data;
    }
    public static double[][] calculateNewSalaryAndBonus(double[][] data) {
        double[][] result = new double[data.length][2];
        for (int i = 0; i < data.length; i++) {
            double rate = data[i][1] > 5 ? 0.05 : 0.02;
            result[i][1] = data[i][0] * rate;
            result[i][0] = data[i][0] + result[i][1];
        }
        return result;
    }
    public static void displayReport(double[][] oldData, double[][] newData) {
        double oldTotal = 0, newTotal = 0, bonusTotal = 0;
        System.out.println("Emp\tYears\tOld Salary\tNew Salary\tBonus");
        for (int i = 0; i < oldData.length; i++) {
            System.out.printf("%d\t%.0f\t%.2f\t%.2f\t%.2f%n",
                    i + 1, oldData[i][1], oldData[i][0], newData[i][0], newData[i][1]);
            oldTotal += oldData[i][0];
            newTotal += newData[i][0];
            bonusTotal += newData[i][1];
        }
        System.out.printf("Total\t\t%.2f\t%.2f\t%.2f%n", oldTotal, newTotal, bonusTotal);
    }
    public static void main(String[] args) {
        double[][] employees = generateEmployeeData(10);
        double[][] updated = calculateNewSalaryAndBonus(employees);
        displayReport(employees, updated);
    }
}
