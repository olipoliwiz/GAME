package Game;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int people = getPositiveNumber(input,
                "Enter the number of players: ");

        int maxPoints = getPositiveNumber(input,
                "Enter the maximum points to play to: ");

        Players[] players = new Players[people];

        for (int i = 0; i < players.length; i++) {
            players[i] = new Players("Player " + (i + 1));
        }

        Players winner = playGame(players, maxPoints);

        System.out.println("\nWinner: " + winner.getName());

        for (Players player : players) {
            displayPlayerStats(player);
        }

        input.close();
    }

    /**
     * Prompts until the user enters a positive integer.
     */
    public static int getPositiveNumber(Scanner input, String prompt) {
        System.out.println(prompt);

        while (true) {
            if (input.hasNextInt()) {
                int number = input.nextInt();

                if (number > 0) {
                    return number;
                }
            } else {
                input.next();
            }

            System.out.println("Enter a positive whole number: ");
        }
    }

    /**
     * Runs player turns until someone reaches the target.
     */
    public static Players playGame(Players[] players, int maxPoints) {
        while (true) {
            for (Players player : players) {
                player.takeTurn();

                if (player.getPoints() >= maxPoints) {
                    return player;
                }
            }
        }
    }

    /**
     * Displays a player's name, points, and number of rolls.
     */
    public static void displayPlayerStats(Players player) {
        System.out.println(player.toString());
    }
}