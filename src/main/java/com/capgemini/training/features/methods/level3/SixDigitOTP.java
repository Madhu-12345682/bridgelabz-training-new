package com.capgemini.training.features.methods.level3;

public class SixDigitOTP {
    static int generateOTP() {
        return (int)(Math.random() * 900000) + 100000;
    }

    static boolean isUnique(int[] otps, int currentIndex, int otp) {
        for (int i = 0; i < currentIndex; i++) {
            if (otps[i] == otp) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int[] otps = new int[10];

        for (int i = 0; i < otps.length; i++) {
            int otp = generateOTP();
            while (!isUnique(otps, i, otp)) {
                otp = generateOTP();
            }
            otps[i] = otp;
        }

        System.out.println("10 Unique Six-Digit OTPs:");
        for (int otp : otps) System.out.println(otp);
    }
}
