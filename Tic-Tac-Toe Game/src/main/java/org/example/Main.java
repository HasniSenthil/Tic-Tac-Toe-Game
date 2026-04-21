package org.example;
/**
 * TicTacToe
 * UC5 checks if a move is valid.
 */
public class Main {

    static char[][] board = {
            {'-', '-', '-'},
            {'-', '-', '-'},
            {'-', '-', '-'}
    };

    public static void main(String[] args) {
        System.out.println(isValidMove(1, 1));
    }

    static boolean isValidMove(int row, int col) {

        // Check bounds
        if (row < 0 || row >= 3 || col < 0 || col >= 3) {
            return false;
        }

        // Check if cell is empty
        return board[row][col] == '-';
    }
}