package com.capgemini.training.features.methods.level3;
public class FootballTeamHeight {
    public static int[] generateHeights() {
        int[] heights = new int[11];
        for (int i = 0; i < heights.length; i++)
            heights[i] = (int)(Math.random() * 101) + 150;
        return heights;
    }
    public static int findSum(int[] heights) {
        int sum = 0;
        for (int i = 0; i < heights.length; i++) sum += heights[i];
        return sum;
    }
    public static double findMean(int[] heights) {
        return (double)findSum(heights) / heights.length;
    }
    public static int findShortest(int[] heights) {
        int shortest = heights[0];
        for (int i = 1; i < heights.length; i++)
            if (heights[i] < shortest) shortest = heights[i];
        return shortest;
    }
    public static int findTallest(int[] heights) {
        int tallest = heights[0];
        for (int i = 1; i < heights.length; i++)
            if (heights[i] > tallest) tallest = heights[i];
        return tallest;
    }
    public static void main(String[] args) {
        int[] heights = generateHeights();
        System.out.print("Player heights: ");
        for (int i = 0; i < heights.length; i++) System.out.print(heights[i] + " ");
        System.out.println("\nShortest height = " + findShortest(heights) + " cm");
        System.out.println("Tallest height = " + findTallest(heights) + " cm");
        System.out.println("Mean height = " + findMean(heights) + " cm");
    }
}
