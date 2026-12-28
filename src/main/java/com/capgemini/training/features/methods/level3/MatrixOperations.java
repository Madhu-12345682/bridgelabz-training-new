package com.capgemini.training.features.methods.level3;
public class MatrixOperations {
    public static double[][] createRandomMatrix(int rows, int columns) {
        double[][] matrix = new double[rows][columns];
        for (int i = 0; i < rows; i++)
            for (int j = 0; j < columns; j++)
                matrix[i][j] = (int)(Math.random() * 9) + 1;
        return matrix;
    }
    public static double[][] add(double[][] a, double[][] b) {
        double[][] result = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++) result[i][j] = a[i][j] + b[i][j];
        return result;
    }
    public static double[][] subtract(double[][] a, double[][] b) {
        double[][] result = new double[a.length][a[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < a[0].length; j++) result[i][j] = a[i][j] - b[i][j];
        return result;
    }
    public static double[][] multiply(double[][] a, double[][] b) {
        double[][] result = new double[a.length][b[0].length];
        for (int i = 0; i < a.length; i++)
            for (int j = 0; j < b[0].length; j++)
                for (int k = 0; k < b.length; k++) result[i][j] += a[i][k] * b[k][j];
        return result;
    }
    public static double[][] transpose(double[][] matrix) {
        double[][] result = new double[matrix[0].length][matrix.length];
        for (int i = 0; i < matrix.length; i++)
            for (int j = 0; j < matrix[0].length; j++) result[j][i] = matrix[i][j];
        return result;
    }
    public static double determinant2(double[][] a) {
        return a[0][0] * a[1][1] - a[0][1] * a[1][0];
    }
    public static double determinant3(double[][] a) {
        return a[0][0] * (a[1][1] * a[2][2] - a[1][2] * a[2][1])
             - a[0][1] * (a[1][0] * a[2][2] - a[1][2] * a[2][0])
             + a[0][2] * (a[1][0] * a[2][1] - a[1][1] * a[2][0]);
    }
    public static double[][] inverse2(double[][] a) {
        double d = determinant2(a);
        if (d == 0) return null;
        return new double[][]{{a[1][1] / d, -a[0][1] / d},
                              {-a[1][0] / d, a[0][0] / d}};
    }
    public static double[][] inverse3(double[][] a) {
        double d = determinant3(a);
        if (d == 0) return null;
        double[][] result = new double[3][3];
        result[0][0] = a[1][1]*a[2][2] - a[1][2]*a[2][1];
        result[0][1] = a[0][2]*a[2][1] - a[0][1]*a[2][2];
        result[0][2] = a[0][1]*a[1][2] - a[0][2]*a[1][1];
        result[1][0] = a[1][2]*a[2][0] - a[1][0]*a[2][2];
        result[1][1] = a[0][0]*a[2][2] - a[0][2]*a[2][0];
        result[1][2] = a[0][2]*a[1][0] - a[0][0]*a[1][2];
        result[2][0] = a[1][0]*a[2][1] - a[1][1]*a[2][0];
        result[2][1] = a[0][1]*a[2][0] - a[0][0]*a[2][1];
        result[2][2] = a[0][0]*a[1][1] - a[0][1]*a[1][0];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++) result[i][j] /= d;
        return result;
    }
    public static void display(double[][] matrix) {
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++)
                System.out.printf("%8.2f", matrix[i][j]);
            System.out.println();
        }
    }
    public static void main(String[] args) {
        double[][] a = createRandomMatrix(3, 3);
        double[][] b = createRandomMatrix(3, 3);
        System.out.println("Matrix A:"); display(a);
        System.out.println("Matrix B:"); display(b);
        System.out.println("Addition:"); display(add(a, b));
        System.out.println("Subtraction:"); display(subtract(a, b));
        System.out.println("Multiplication:"); display(multiply(a, b));
        System.out.println("Transpose of A:"); display(transpose(a));
        System.out.println("Determinant of A = " + determinant3(a));
        double[][] inverse = inverse3(a);
        if (inverse == null) System.out.println("A has no inverse.");
        else { System.out.println("Inverse of A:"); display(inverse); }
        double[][] sample = {{2, 1}, {5, 3}};
        System.out.println("2x2 determinant = " + determinant2(sample));
        System.out.println("2x2 inverse:");
        display(inverse2(sample));
    }
}
