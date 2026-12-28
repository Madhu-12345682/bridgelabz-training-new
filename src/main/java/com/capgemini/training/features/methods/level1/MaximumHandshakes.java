package com.capgemini.training.features.methods.level1;
import java.util.Scanner;
public class MaximumHandshakes {
    public static int calculateHandshakes(int people) {
        return people * (people - 1) / 2;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of people: ");
        int people = sc.nextInt();
        if (people < 0) {
            System.out.println("Number of people cannot be negative.");
        } else {
            System.out.println("Maximum handshakes = " + calculateHandshakes(people));
        }
        sc.close();
    }
}
