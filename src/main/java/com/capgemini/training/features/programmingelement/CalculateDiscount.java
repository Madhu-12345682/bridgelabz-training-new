package com.capgemini.training.features.programmingelement;
class CalculateDiscount {
    public static void main(String[] args) {
        // Declaring variables
        double fee = 125000;
        double discountPercent = 10;
        // Calculating discount amount
        double discount = (fee * discountPercent) / 100;
        // Calculating final fee
        double finalFee = fee - discount;
        // Displaying result
        System.out.println("The discount amount is INR " + discount + " and final discounted fee is INR " + finalFee);
    }
}