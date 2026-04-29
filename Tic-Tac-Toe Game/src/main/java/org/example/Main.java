package org.example;
/**
 * TicTacToe
 * UC8 controls the continuous game loop and alternates
 * turns until the game ends.
 */
public class Main{

    static boolean isHumanTurn = true;
    static boolean gameOver = false;

    /**
     * Entry point of the program. Demonstrates the structure
     * of a continuous game loop.
     */
    public static void main(String[] args) {

        while (!gameOver) {

            if (isHumanTurn) {
                System.out.println("Human's Turn");
                // Here you will call human move logic (UC3 + UC4 + UC5 + UC6)
            } else {
                System.out.println("Computer's Turn");
                // Here you will call computerMove() (UC7)
            }

            // Placeholder checks (to be implemented in next UC)
            if (checkWin() || checkDraw()) {
                gameOver = true;
                System.out.println("Game Over!");
            } else {
                // Switch turn
                isHumanTurn = !isHumanTurn;
            }
        }
    }

    /**
     * Placeholder for win checking logic (UC9).
     */
    static boolean checkWin() {
        return false;
    }

    /**
     * Placeholder for draw checking logic.
     */
    static boolean checkDraw() {
        return false;
    }
}