package com.capgemini.training.features.methods.level1;
import java.util.Scanner;
public class HandshakesCalculation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of people: ");
        int people = sc.nextInt();
        if (people < 0) {
            System.out.println("Number of people cannot be negative.");
        } else {
            int handshakes = people * (people - 1) / 2;
            System.out.println("Maximum handshakes = " + handshakes);
        }
        sc.close();
    }
}
