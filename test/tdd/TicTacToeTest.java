package tdd;

import org.junit.Before; // JUnit 4 annotation for setup
import org.junit.Test;   // JUnit 4 annotation for a test method
import static org.junit.Assert.*; // JUnit 4 assertions

public class TicTacToeTest {

    private TicTacToe game; // Declare a TicTacToe instance for testing
    private Board board;    // Add a Board instance for testing
    private Player playerX; // Declare Player instances for testing
    private Player playerO; //Declare Player instances for testing

    @Before // This method runs before each test
    public void setUp() {
        // Initialize TicTacToe object before each test
        game = new TicTacToe();
        board = new Board(3); // Start with a 3x3 board for most tests
        playerX = new Player("TEST-PLAYER-X", 1, 'X');
        playerO = new Player("TEST-PLAYER-O", 2, 'O');
    }
    @Test
    public void testCheckWin_basicHorizontalWin() {
        char playerMarker = 'X';

        // Scenario: Player 'X' wins in the first row on a 3x3 board
        board.placeTheMove(playerMarker, 1); // Top-left
        board.placeTheMove(playerMarker, 2); // Top-middle
        board.placeTheMove(playerMarker, 3); // Top-right

        // Assert that checkWin returns true for player 'X'
        assertTrue("Player X should win horizontally in the first row", board.checkWin(playerMarker));

        // Assert that checkWin returns false for player 'O' (who didn't make these moves)
        assertFalse("Player O should not win with X's moves", board.checkWin('O'));

        // Reset board and verify no win on empty board
        board = new Board(3);
        assertFalse("Empty board should not result in a win", board.checkWin(playerMarker));
    }

    @Test
    public void testIsFull() {
        // Test case 1: Brand new, empty board should not be full
        assertFalse("An empty board should not be full", board.isFull());

        // Test case 2: Fill the entire 3x3 board (9 positions) and check if it's full
        // Place markers in all cells
        for (int i = 1; i <= 9; i++) {
            board.placeTheMove('X', i);
        }
        assertTrue("A completely filled board should be full", board.isFull());

        // Test case 3: Board partially filled should not be full
        board = new Board(3); // Reset the board
        board.placeTheMove('X', 1);
        board.placeTheMove('O', 2);
        assertFalse("A partially filled board should not be full", board.isFull());

        // Test case 4: Test with a larger board (e.g., 4x4)
        Board largeBoard = new Board(4); // 16 cells
        assertFalse("An empty 4x4 board should not be full", largeBoard.isFull());
        for (int i = 1; i <= 16; i++) {
            largeBoard.placeTheMove('X', i);
        }
        assertTrue("A completely filled 4x4 board should be full", largeBoard.isFull());
    }

    @Test
    public void testIsValidPosition() {
        // Test case 1: Valid positions on an empty 3x3 board (1-9)
        assertTrue("Position 1 should be valid on empty board", board.isValidPosition("1"));
        assertTrue("Position 5 should be valid on empty board", board.isValidPosition("5"));
        assertTrue("Position 9 should be valid on empty board", board.isValidPosition("9"));

        // Test case 2: Invalid positions - out of bounds for a 3x3 board
        assertFalse("Position 0 should be out of bounds", board.isValidPosition("0"));
        assertFalse("Position 10 should be out of bounds", board.isValidPosition("10"));
        assertFalse("Position -5 should be out of bounds", board.isValidPosition("-5"));

        // Test case 3: Invalid positions - non-numeric input
        assertFalse("Non-numeric input 'abc' should be invalid", board.isValidPosition("abc"));
        assertFalse("Empty string should be invalid", board.isValidPosition(""));
        assertFalse("Null input should be invalid", board.isValidPosition(null));

        // Test case 4: Occupied cell
        board.placeTheMove('X', 5); // Place an 'X' at position 5
        assertFalse("Position 5 should be invalid after being occupied", board.isValidPosition("5"));
        assertTrue("Position 1 should still be valid after position 5 is occupied", board.isValidPosition("1"));

        // Test case 5: Different board sizes - example for a 4x4 board
        Board board4x4 = new Board(4);
        assertTrue("Position 1 for 4x4 board should be valid", board4x4.isValidPosition("1"));
        assertTrue("Position 16 for 4x4 board should be valid", board4x4.isValidPosition("16"));
        assertFalse("Position 17 for 4x4 board should be invalid", board4x4.isValidPosition("17"));
    }

    @Test
    public void testHandleWinner() {
        // Initial state: both players have 0 wins
        assertEquals("Player X should start with 0 wins", 0, playerX.getNumberOfWins());
        assertEquals("Player O should start with 0 wins", 0, playerO.getNumberOfWins());

        // Scenario 1: Player X wins
        game.handleWinner(playerX); // Call the public test helper method
        assertEquals("Player X's wins should be 1 after winning", 1, playerX.getNumberOfWins());
        assertEquals("Player O's wins should remain 0", 0, playerO.getNumberOfWins());

        // Scenario 2: Player O wins (after Player X won once)
        game.handleWinner(playerO);
        assertEquals("Player X's wins should remain 1", 1, playerX.getNumberOfWins());
        assertEquals("Player O's wins should be 1 after winning", 1, playerO.getNumberOfWins());

        // Scenario 3: Player X wins again
        game.handleWinner(playerX);
        assertEquals("Player X's wins should be 2 after winning again", 2, playerX.getNumberOfWins());
        assertEquals("Player O's wins should remain 1", 1, playerO.getNumberOfWins());
    }

    @Test
    public void testVerifyBoardSize() {
        // Valid inputs (3-10 inclusive)
        assertTrue("Minimum valid size (3) - should be accepted", game.verifyBoardSize("3"));
        assertTrue("Maximum valid size (10) - should be accepted", game.verifyBoardSize("10"));
        assertTrue("Middle valid size (5) - should be accepted", game.verifyBoardSize("5"));

        // Invalid numeric inputs
        assertFalse("Size below minimum (2) - should be rejected", game.verifyBoardSize("2"));
        assertFalse("Size above maximum (11) - should be rejected", game.verifyBoardSize("11"));

        // Non-numeric inputs
        assertFalse("Alphabetic input - should be rejected", game.verifyBoardSize("abc"));
        assertFalse("Empty string - should be rejected", game.verifyBoardSize(""));
        assertFalse("Null input - should be rejected", game.verifyBoardSize(null));
    }
}