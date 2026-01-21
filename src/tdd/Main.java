/******************
 Name: Roy Carmelli
 ID: 323834515
 Assignment: ass6
 *******************/
package tdd;

import java.util.InputMismatchException; // Import for scanner input validation
import java.util.Scanner; // Import Scanner for user input

public class Main {
    public static void main(String[] args) {
        Scanner mainScanner = new Scanner(System.in); // Scanner for main menu input
        int numHumanPlayers = -1;
        boolean validInput = false;

        // Display a message to the user only at the very beginning of the game
        System.out.println("How many players [0-2]?");

        while (!validInput) {
            try {
//                System.out.print("Enter your choice (0, 1, or 2): ");
                numHumanPlayers = mainScanner.nextInt();

                if (numHumanPlayers >= 0 && numHumanPlayers <= 2) { //
                    validInput = true;
                } else {
                    System.out.println("Invalid input. Please enter a number between 0 and 2.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number (0, 1, or 2).");
                mainScanner.next(); // Consume the invalid input
            }
        }

        TicTacToe game;
        Player player1;
        Player player2;

        switch (numHumanPlayers) {
            case 0: // Simulated game between two auto-players
                player1 = new AutoPlayer("AUTO-PLAYER-X", 1, 'X');
                player2 = new AutoPlayer("AUTO-PLAYER-O", 2, 'O');
                System.out.println("Starting a simulated game between two AutoPlayers.");
                break;
            case 1: // One human and one AutoPlayer
                player1 = new Player("PLAYER-X", 1, 'X'); // Human Player
                player2 = new AutoPlayer("AUTO-PLAYER-O", 2, 'O');
                System.out.println("Starting a game: Human Player vs. AutoPlayer.");
                break;
            case 2: // Two human players.
                player1 = new Player("PLAYER-X", 1, 'X');
                player2 = new Player("PLAYER-O", 2, 'O');
                System.out.println("Starting a game: Two Human Players.");
                break;
            default:
                // This case should ideally not be reached due to the while loop validation
                player1 = new Player("PLAYER-X", 1, 'X'); // Default to human players
                player2 = new Player("PLAYER-O", 2, 'O');
                System.out.println("Unexpected error. Defaulting to two human players.");
                break;
        }

        // Use the TicTacToe class constructor, which accepts two players as input
        game = new TicTacToe(player1, player2);
        game.play(); // Start the game
        mainScanner.close(); // Close the scanner used in Main
    }
}