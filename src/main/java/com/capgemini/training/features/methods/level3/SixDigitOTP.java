package com.capgemini.training.features.methods.level3;
public class SixDigitOTP {
    public static int generateOTP() {
        return (int)(Math.random() * 900000) + 100000;
    }
    public static boolean areUnique(int[] otps) {
        for (int i = 0; i < otps.length; i++)
            for (int j = i + 1; j < otps.length; j++)
                if (otps[i] == otps[j]) return false;
        return true;
    }
    public static void main(String[] args) {
        int[] otps = new int[10];
        for (int i = 0; i < otps.length; i++) otps[i] = generateOTP();
        for (int i = 0; i < otps.length; i++)
            System.out.println("OTP " + (i + 1) + " = " + otps[i]);
        System.out.println("All OTPs are unique = " + areUnique(otps));
    }
}
