package Game;
import java.util.Scanner;

/**
 * MAIN METHOD
 * @author Oliver Baumgart
 * @version 11/23/26
 * CMSC 255 - game project
 */


// We need to make sure that all variable names are matching and inheritance and polymorphism is implemented throughout the classes.
public class Main {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int people = getPositiveNumber(input, "Enter the number of players: ");

        while (people < 2)
        {
            people = getPositiveNumber(input,
                    "You need at least 2 players: ");
        }

        int maxPoints = getPositiveNumber(input, "Enter the maximum points to play to: ");

        Players[] players = new Players[people];
        for (int i = 0; i < players.length; i++)
        {
            players[i] = new Players("Player " + (i + 1));
        }
        Players winner = playGame(players, maxPoints, input);

        System.out.println("\nWinner: " + winner.getName());

        System.out.println("\nFinal Player Statistics:");

        for (Players player : players)
        {
            displayPlayerStats(player);
        }

        input.close();
    }

    /**
     * makes sure user inputs a positive num
     */
    public static int getPositiveNumber(Scanner input, String prompt)
    {
        System.out.println(prompt);

        while (true)
        {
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
     * runs player turn
     */
    public static Players playGame(Players[] players, int maxPoints, Scanner input)
    {

        Board board = new Board();

        while (true)
        {
            for (Players player : players) {

                player.takeTurn(input, board, maxPoints);

                if (player.getPoints() >= maxPoints) {
                    return player;
                }
            }
        }
    }

    /**
     * displays player stats
     */
    public static void displayPlayerStats(Players player)
    {
        System.out.println(player.toString());
    }
}