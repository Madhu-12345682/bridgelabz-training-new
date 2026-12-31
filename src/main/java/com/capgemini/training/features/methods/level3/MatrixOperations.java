package com.capgemini.training.features.methods.level3;

public class MatrixOperations {
    static int[][] createMatrix(int rows, int columns) {
        int[][] matrix = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                matrix[i][j] = (int)(Math.random() * 9) + 1;
            }
        }
        return matrix;
    }

    static int[][] add(int[][] a, int[][] b) {
        int[][] result = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[i][j] = a[i][j] + b[i][j];
            }
        }
        return result;
    }

    static int[][] subtract(int[][] a, int[][] b) {
        int[][] result = new int[a.length][a[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[0].length; j++) {
                result[i][j] = a[i][j] - b[i][j];
            }
        }
        return result;
    }

    static int[][] multiply(int[][] a, int[][] b) {
        int[][] result = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < b[0].length; j++) {
                for (int k = 0; k < b.length; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return result;
    }

    static int[][] transpose(int[][] matrix) {
        int[][] result = new int[matrix[0].length][matrix.length];
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                result[j][i] = matrix[i][j];
            }
        }
        return result;
    }

    static int determinant2(int[][] m) {
        return m[0][0] * m[1][1] - m[0][1] * m[1][0];
    }

    static int determinant3(int[][] m) {
        return m[0][0] * (m[1][1] * m[2][2] - m[1][2] * m[2][1])
             - m[0][1] * (m[1][0] * m[2][2] - m[1][2] * m[2][0])
             + m[0][2] * (m[1][0] * m[2][1] - m[1][1] * m[2][0]);
    }

    static double[][] inverse2(int[][] m) {
        int det = determinant2(m);
        if (det == 0) return null;

        double[][] result = new double[2][2];
        result[0][0] = (double)m[1][1] / det;
        result[0][1] = (double)-m[0][1] / det;
        result[1][0] = (double)-m[1][0] / det;
        result[1][1] = (double)m[0][0] / det;
        return result;
    }

    static double[][] inverse3(int[][] m) {
        int det = determinant3(m);
        if (det == 0) return null;

        double[][] result = new double[3][3];

        result[0][0] = (double)(m[1][1] * m[2][2] - m[1][2] * m[2][1]) / det;
        result[0][1] = (double)(m[0][2] * m[2][1] - m[0][1] * m[2][2]) / det;
        result[0][2] = (double)(m[0][1] * m[1][2] - m[0][2] * m[1][1]) / det;
        result[1][0] = (double)(m[1][2] * m[2][0] - m[1][0] * m[2][2]) / det;
        result[1][1] = (double)(m[0][0] * m[2][2] - m[0][2] * m[2][0]) / det;
        result[1][2] = (double)(m[0][2] * m[1][0] - m[0][0] * m[1][2]) / det;
        result[2][0] = (double)(m[1][0] * m[2][1] - m[1][1] * m[2][0]) / det;
        result[2][1] = (double)(m[0][1] * m[2][0] - m[0][0] * m[2][1]) / det;
        result[2][2] = (double)(m[0][0] * m[1][1] - m[0][1] * m[1][0]) / det;

        return result;
    }

    static void display(int[][] matrix) {
        for (int[] row : matrix) {
            for (int value : row) System.out.printf("%4d", value);
            System.out.println();
        }
    }

    static void display(double[][] matrix) {
        if (matrix == null) {
            System.out.println("Inverse does not exist.");
            return;
        }
        for (double[] row : matrix) {
            for (double value : row) System.out.printf("%8.2f", value);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int[][] a = createMatrix(3, 3);
        int[][] b = createMatrix(3, 3);

        System.out.println("Matrix A:");
        display(a);
        System.out.println("Matrix B:");
        display(b);

        System.out.println("Addition:");
        display(add(a, b));
        System.out.println("Subtraction:");
        display(subtract(a, b));
        System.out.println("Multiplication:");
        display(multiply(a, b));
        System.out.println("Transpose of A:");
        display(transpose(a));
        System.out.println("Determinant of A: " + determinant3(a));
        System.out.println("Inverse of A:");
        display(inverse3(a));

        int[][] small = createMatrix(2, 2);
        System.out.println("2x2 Matrix:");
        display(small);
        System.out.println("2x2 Determinant: " + determinant2(small));
        System.out.println("2x2 Inverse:");
        display(inverse2(small));
    }
}
