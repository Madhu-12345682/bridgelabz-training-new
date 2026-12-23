
package com.capgemini.training.features.controlflow.level3;

public class DayOfWeek {
    public static void main(String[] args) {

        if (args.length != 3) {
            System.out.println("Enter month, day and year");
            return;
        }

        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        if (m < 1 || m > 12 || d < 1 || d > 31) {
            System.out.println("Invalid date");
            return;
        }

        int y0 = y - (14 - m) / 12;

        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        int m0 = m + 12 * ((14 - m) / 12) - 2;

        int day = (d + x + (31 * m0) / 12) % 7;

        if (day == 0) {
            System.out.println("Sunday");
        } else if (day == 1) {
            System.out.println("Monday");
        } else if (day == 2) {
            System.out.println("Tuesday");
        } else if (day == 3) {
            System.out.println("Wednesday");
        } else if (day == 4) {
            System.out.println("Thursday");
        } else if (day == 5) {
            System.out.println("Friday");
        } else {
            System.out.println("Saturday");
        }
    }
}
