package Game;
import java.util.Scanner;

/**
 * MAIN METHOD
 * @author Oliver Baumgart
 * @version 11/23/26
 * CMSC 255 - game project
 */

public class Players
{
    private String name;
    private int playerScore;
    private int rollCount;
    private Roll die;
    /**
     * creates blank player
     */
    public Players(String name) {
        this.name = name;
        playerScore = 0;
        rollCount = 0;
        die = new Roll();
    }

    /**
     * gets name of player
     */
    public String getName() {
        return name;
    }

    /**
     * return player points
     */
    public int getPoints() {
        return playerScore;
    }

    /**
     * returns num of rolls
     */
    public int getRollCount() {
        return rollCount;
    }

    /**
     * point adder thing
     */
    public void addPoints(int points)
    {
        playerScore += points;
    }

    /**
     * changes total score
     */
    public void setPlayerScore(int points)
    {
        playerScore = points;
    }

    /**
     * rolls die and keeps track of roll count
     */
    public void roll()
    {
        die.rollDice();
        rollCount++;
    }

    /**
     * players turn
     */
    public void takeTurn(Scanner input, Board board, int maxPoints)
    {
        int turnPoints = 0;
        boolean keepRolling = true;
        System.out.println("\n" + name + "'s turn!");
        while (keepRolling)
        {
            roll();
            int die1 = die.getDie1();
            int die2 = die.getDie2();
            System.out.println("You rolled: " + die1 + " and " + die2);

            if (die.rolledOne())
            {
                System.out.println("Bust! You lost your turn points.");
                turnPoints = 0;
                break;
            }
            int points = board.getPoints(die1, die2);

            if (die.isDoubles())
            {
                System.out.println("You rolled doubles!");
                CriticalBoard critical = new CriticalBoard();
                critical.applyEffect(this);
                int multiplier = critical.getMultiplier();

                if (multiplier > 1)
                {
                    points *= multiplier;
                }
            }

            turnPoints += points;

            System.out.println("Turn points: " + turnPoints);
            System.out.println("Current score: " + playerScore);

            if (playerScore + turnPoints >= maxPoints)
            {
                addPoints(turnPoints);
                System.out.println("You reached the target score!");
                return;
            }

            System.out.print("Roll again? (yes/no): ");
            String answer = input.next();

            if (!answer.equalsIgnoreCase("yes"))
            {
                keepRolling = false;
            }
        }

        addPoints(turnPoints);

        System.out.println("Total score: " + playerScore);
    }

    /**
     * returns player stats
     */
    @Override
    public String toString() {
        return name + " | Score: " + playerScore + " | Rolls: " + rollCount;
    }
}






