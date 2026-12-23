package com.capgemini.training.features.programmingelement;
class DividePens {
    public static void main(String[] args) {
        // Declaring variables
        int totalPens = 14;
        int numberOfStudents = 3;
        // Calculating pens per student
        int pensPerStudent = totalPens / numberOfStudents;
        // Calculating remaining pens
        int remainingPens = totalPens % numberOfStudents;
        // Displaying result
        System.out.println("The Pen Per Student is " + pensPerStudent + " and the remaining pens not distributed are " + remainingPens);
    }
}