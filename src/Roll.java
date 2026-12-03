/**
 * Roll
 * the class represents the two dice a player rolls in Roly-Poly
 * @author Gavin Benedict
 * @version 11/5/2026
 * CMSC 255 003
 */
public class Roll {
    private int die1;
    private int die2;

    /**
     * creates a Roll with both dice starting at 0 because they have not been rolled yet
     */
    public Roll() {
        this.die1 = 0;
        this.die2 = 0;
    }

    /**
     * creates a Roll with the dice set to the values given, which is used for testing
     * @param die1 the value of the first die
     * @param die2 the value of the second die
     */
    public Roll(int die1, int die2) {
        this.die1 = die1;
        this.die2 = die2;
    }

    /**
     * rolls both dice, giving each one a random number from 1 to 6
     */
    public void rollDice() {
        die1 = (int) (Math.random() * 6) + 1;
        die2 = (int) (Math.random() * 6) + 1;
    }

    /**
     * checks if both dice landed on the same number
     * @return true if the dice match, false if they do not
     */
    public boolean isDoubles() {
        return die1 == die2;
    }

    /**
     * checks if either die landed on a 1, which means the player busts
     * @return true if either die is a 1, false if neither is
     */
    public boolean rolledOne() {
        return die1 == 1 || die2 == 1;
    }

    /**
     * gets the value of the first die
     * @return the value of die1
     */
    public int getDie1() {
        return die1;
    }

    /**
     * gets the value of the second die
     * @return the value of die2
     */
    public int getDie2() {
        return die2;
    }

    /**
     * returns the two dice values as text
     * @return a String showing what was rolled
     */

    public String toString() {
        return "You rolled a " + die1 + " and a " + die2;
    }
}