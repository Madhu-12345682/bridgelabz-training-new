package com.capgemini.training.features.methods.level1;
import java.util.Scanner;
public class SmallestLargest {
    public static void findSmallestLargest(int a, int b, int c) {
        int smallest = a;
        int largest = a;
        if (b < smallest) {
            smallest = b;
        }
        if (c < smallest) {
            smallest = c;
        }
        if (b > largest) {
            largest = b;
        }
        if (c > largest) {
            largest = c;
        }
        System.out.println("Smallest = " + smallest);
        System.out.println("Largest = " + largest);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter three numbers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        findSmallestLargest(a, b, c);
        sc.close();
    }
}
