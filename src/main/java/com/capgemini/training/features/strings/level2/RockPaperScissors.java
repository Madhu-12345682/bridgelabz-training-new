package com.capgemini.training.features.strings.level2;

import java.util.Scanner;

public class RockPaperScissors {
    static String getComputerChoice() {
        int choice = (int)(Math.random() * 3);

        if (choice == 0) return "Rock";
        if (choice == 1) return "Paper";
        return "Scissors";
    }

    static String findWinner(String player, String computer) {
        if (player.equals(computer)) return "Draw";

        if (player.equals("Rock") && computer.equals("Scissors") ||
            player.equals("Paper") && computer.equals("Rock") ||
            player.equals("Scissors") && computer.equals("Paper")) {
            return "Player";
        }
        return "Computer";
    }

    static String[][] getStatistics(int playerWins, int computerWins, int draws, int games) {
        String[][] result = new String[3][2];

        result[0][0] = "Player";
        result[0][1] = String.valueOf(Math.round(playerWins * 10000.0 / games) / 100.0);

        result[1][0] = "Computer";
        result[1][1] = String.valueOf(Math.round(computerWins * 10000.0 / games) / 100.0);

        result[2][0] = "Draws";
        result[2][1] = String.valueOf(draws);

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of games: ");
        int games = sc.nextInt();

        if (games <= 0) {
            System.out.println("Enter a valid number of games.");
            return;
        }

        int playerWins = 0;
        int computerWins = 0;
        int draws = 0;

        System.out.println("1. Rock  2. Paper  3. Scissors");

        for (int i = 1; i <= games; i++) {
            System.out.print("Enter your choice for game " + i + ": ");
            int choice = sc.nextInt();

            if (choice < 1 || choice > 3) {
                System.out.println("Invalid choice. Try again.");
                i--;
                continue;
            }

            String player = choice == 1 ? "Rock" : choice == 2 ? "Paper" : "Scissors";
            String computer = getComputerChoice();
            String winner = findWinner(player, computer);

            if (winner.equals("Player")) playerWins++;
            else if (winner.equals("Computer")) computerWins++;
            else draws++;

            System.out.println("Player: " + player + " | Computer: " + computer + " | Winner: " + winner);
        }

        String[][] statistics = getStatistics(playerWins, computerWins, draws, games);

        System.out.println("\nResult Statistics");
        System.out.println("Result\t\tValue");
        System.out.println("Player Wins\t" + playerWins);
        System.out.println("Computer Wins\t" + computerWins);
        System.out.println("Draws\t\t" + draws);
        System.out.println("Player Win %\t" + statistics[0][1] + "%");
        System.out.println("Computer Win %\t" + statistics[1][1] + "%");
    }
}
