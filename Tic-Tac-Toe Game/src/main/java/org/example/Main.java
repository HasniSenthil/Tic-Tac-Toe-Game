package org.example;
import java.util.Scanner;

/**
 * TicTacToe
 * UC3 reads a slot number from the user.
 */
public class Main {

    public static void main(String[] args) {
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
    }

    static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter slot (1-9): ");
        return scanner.nextInt();
    }
}