package tdd;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AutoPlayer extends Player {
    public AutoPlayer(String name, int id, char marker) {
        super(name, id, marker);
    }
    @Override
    public void move(Board board) {
        System.out.println("Player " + this.getName() + ", is making a move...");
        board.print(); // Still print the board before the move

        // Find all available (empty) positions on the board
        List<Integer> availablePositions = new ArrayList<>();
        int boardSize = board.getBoardSize();
        for (int i = 1; i <= boardSize * boardSize; i++) {
            if (board.isValidPosition(String.valueOf(i))) { // isValidPosition checks if it's empty
                availablePositions.add(i);
            }
        }
        // Randomly select one of the available positions
        if (!availablePositions.isEmpty()) {
            Random random = new Random();
            int randomIndex = random.nextInt(availablePositions.size());
            int chosenMove = availablePositions.get(randomIndex);

            System.out.println("Player " + this.getName() + " chose position: " + chosenMove); // Show selected move
            board.placeTheMove(this.getMarker(), chosenMove);
        } else {
            // This case should ideally be caught by isFull() check before move() is called
            System.out.println("No available moves found for " + this.getName() + " (Board is full).");
        }
    }
}
