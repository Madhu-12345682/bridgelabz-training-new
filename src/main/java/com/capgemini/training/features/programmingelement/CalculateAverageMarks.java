package com.capgemini.training.features.programmingelement;
class CalculateAverageMarks {
    public static void main(String[] args) {
        String studentName = "Sam";
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int totalSubjects = 3;
        int maximumMarks = 100;

        // Calculating total and average
        int totalMarks = mathsMarks + physicsMarks + chemistryMarks;
        double averageMarks = (double) totalMarks / totalSubjects;

        // Calculating average percentage
        double averagePercentage = (averageMarks / maximumMarks) * 100;

        // Displaying result
        System.out.println(studentName + "'s average mark in PCM is " + averagePercentage + "%");
    }
}