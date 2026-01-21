package tdd;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.ArrayList; // Added import
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class AutoPlayerTest {

    private AutoPlayer autoPlayer;
    private Board board; // This board will be used to initialize the state for specific tests
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @Before
    public void setUp() {
        // Set up AutoPlayer and a new board for each test
        autoPlayer = new AutoPlayer("AutoX", 1, 'X'); // Use the corrected constructor
        board = new Board(3); // 3x3 board for testing

        // Redirect System.out to capture console output for testing print statements
        System.setOut(new PrintStream(outContent));
    }

    @Test
    public void testAutoPlayerMove_validAndEmptyPositionChosen() {
        // Test that AutoPlayer chooses a valid and empty position
        // Place some markers to ensure it doesn't just pick '1' every time
        board.placeTheMove('O', 1);
        board.placeTheMove('O', 2);
        board.placeTheMove('O', 3);
        board.placeTheMove('O', 4);
        board.placeTheMove('O', 5);

        autoPlayer.move(board); // AutoPlayer makes its move

        // After the move, exactly one new cell should be occupied by 'X'
        int occupiedCount = 0;
        int lastMovePosition = -1; // To store the chosen position by autoPlayer

        for (int i = 1; i <= board.getBoardSize() * board.getBoardSize(); i++) {
            // Check if the cell is NOT valid (meaning it's now occupied)
            if (!board.isValidPosition(String.valueOf(i))) {
                occupiedCount++;
                // Convert 1-based index to 0-based array coordinates to check the marker
                int r = (i - 1) / board.getBoardSize();
                int c = (i - 1) % board.getBoardSize();
                // Check if the newly occupied cell contains the autoPlayer's marker
                if (board.board[r][c] == autoPlayer.getMarker()) { // Directly accessing private board field for simplicity here, typically avoid this in unit tests.
                    lastMovePosition = i;
                }
            }
        }
        // We initially placed 5 O's, so total occupied should be 6 after X's move.
        assertEquals("Total occupied cells should be 6 (5 O's + 1 X)", 6, occupiedCount);
        assertTrue("AutoPlayer must have placed its marker 'X'", lastMovePosition != -1);

        // Verify the output contains the chosen position
        String output = outContent.toString();
        assertTrue("Output should indicate which position was chosen", output.contains("chose position: " + lastMovePosition));
    }

    @Test
    public void testAutoPlayerMove_alwaysChoosesAvailableCell() {
        // This test runs multiple times to increase confidence in randomness
        // and ensure it never tries to pick an invalid or occupied cell.
        Set<Integer> occupiedCells = new HashSet<>();
        int boardSize = board.getBoardSize();
        int totalCells = boardSize * boardSize;

        // Fill most of the board, leaving only a few cells empty.
        // Example: Leave positions 7, 8, 9 empty on a 3x3 board.
        // Adjust loop to ensure at least two spots are left for the test
        for (int i = 1; i <= totalCells - 3; i++) { // Leave 3 cells empty, e.g., 7,8,9 for 3x3
            board.placeTheMove('O', i);
            occupiedCells.add(i);
        }

        // Find the actual remaining empty cells before AutoPlayer moves
        List<Integer> initialEmptyCells = new ArrayList<>();
        for (int i = 1; i <= totalCells; i++) {
            if (board.isValidPosition(String.valueOf(i))) {
                initialEmptyCells.add(i);
            }
        }
        assertTrue("Should have at least 2 empty cells remaining for test", initialEmptyCells.size() >= 2);


        // Now let AutoPlayer make a move multiple times (resetting board each time in loop)
        for (int i = 0; i < 10; i++) { // Run 10 iterations to increase chance of hitting different cells
            Board currentTestBoard = new Board(boardSize);
            // Re-fill the board with O's leaving the same spots empty for consistency
            for (int j = 1; j <= totalCells - 3; j++) {
                currentTestBoard.placeTheMove('O', j);
            }

            outContent.reset(); // Clear output for this iteration
            autoPlayer.move(currentTestBoard);

            // Get the position chosen by autoPlayer from the output (this assumes specific output format)
            String output = outContent.toString();
            // Extract number from "chose position: X"
            String chosenPosStr = output.substring(output.lastIndexOf(":") + 1).trim();
            int chosenPos = Integer.parseInt(chosenPosStr);

            // Assert that the chosen position was initially one of the empty cells
            assertTrue("Chosen position " + chosenPos + " must be one of the initially available cells", initialEmptyCells.contains(chosenPos));
            // Assert that the chosen position is now occupied by AutoPlayer's marker
            int r = (chosenPos - 1) / boardSize;
            int c = (chosenPos - 1) % boardSize;
            assertEquals("Chosen position " + chosenPos + " should now be occupied by AutoPlayer's marker", autoPlayer.getMarker(), currentTestBoard.board[r][c]);
        }
    }

    @Test
    public void testAutoPlayerOutputFormat() {
        // Check if the output format is as expected
        autoPlayer.move(board);
        String output = outContent.toString();
        // Check for specific lines in the output as seen in human player
        assertTrue("Output should contain 'is making a move...' line", output.contains("is making a move..."));
        assertTrue("Output should contain 'chose position: ' line", output.contains("chose position:"));
    }

    // Restore original System.out after all tests
    @org.junit.After
    public void restoreStreams() {
        System.setOut(originalOut);
    }
}