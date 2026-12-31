package com.capgemini.training.features.methods.level3;

public class FootballTeamHeight {
    static int[] heights = new int[11];

    static void generateHeights() {
        for (int i = 0; i < heights.length; i++) {
            heights[i] = (int)(Math.random() * 101) + 150;
        }
    }

    static int findSum() {
        int sum = 0;
        for (int height : heights) sum += height;
        return sum;
    }

    static double findMean() {
        return (double)findSum() / heights.length;
    }

    static int findShortest() {
        int shortest = heights[0];
        for (int height : heights) {
            if (height < shortest) shortest = height;
        }
        return shortest;
    }

    static int findTallest() {
        int tallest = heights[0];
        for (int height : heights) {
            if (height > tallest) tallest = height;
        }
        return tallest;
    }

    public static void main(String[] args) {
        generateHeights();
        System.out.println("Player Heights:");
        for (int height : heights) System.out.println(height + " cm");
        System.out.println("Mean Height: " + findMean() + " cm");
        System.out.println("Shortest Height: " + findShortest() + " cm");
        System.out.println("Tallest Height: " + findTallest() + " cm");
    }
}
