package tdd;

public class Board {
    private int boardSize;
    char[][] board;

    private Board() {}

    public Board(int boardSize) {
        this.boardSize = boardSize;
        this.setBoard();
    }

    public void setBoardSize(int boardSize) {
        this.boardSize = boardSize;
    }

    public int getBoardSize() {
        return this.boardSize;
    }

    private void setBoard() {
        this.board = new char[this.boardSize][this.boardSize];

        for (int i = 0; i < this.boardSize; ++i) {
            for (int j = 0; j < board[0].length; ++j) {
                board[i][j] = ' ';
            }
        }
    }

    public void print() {
        StringBuilder topBottomBoundary = new StringBuilder();

        topBottomBoundary.append("+---".repeat(Math.max(0, this.boardSize)));
        topBottomBoundary.append("+");

        for (char[] row : this.board) {
            System.out.println(topBottomBoundary);

            for (char cell : row) {
                System.out.print("| " + cell + " ");
            }
            System.out.println("|");
        }
        System.out.println(topBottomBoundary);
        System.out.println();
    }

    public void placeTheMove(char checkMark, int movePosition) {
        int i = (movePosition - 1) / this.board.length;
        int j = (movePosition - 1) % this.board.length;
        this.board[i][j] = checkMark;
    }

    public boolean checkWin(char player) {
        // Check rows
        for (int i = 0; i < boardSize; i++) {
            boolean rowWin = true;
            for (int j = 0; j < boardSize; j++) {
                if (board[i][j] != player) {
                    rowWin = false;
                    break;
                }
            }
            if (rowWin) return true;
        }

        // Check columns
        for (int j = 0; j < boardSize; j++) {
            boolean colWin = true;
            for (int i = 0; i < boardSize; i++) {
                if (board[i][j] != player) {
                    colWin = false;
                    break;
                }
            }
            if (colWin) return true;
        }

        // Check main diagonal (top-left to bottom-right)
        boolean mainDiagWin = true;
        for (int i = 0; i < boardSize; i++) {
            if (board[i][i] != player) {
                mainDiagWin = false;
                break;
            }
        }
        if (mainDiagWin) return true;

        // Check anti-diagonal (top-right to bottom-left)
        boolean antiDiagWin = true;
        for (int i = 0; i < boardSize; i++) {
            if (board[i][boardSize - 1 - i] != player) {
                antiDiagWin = false;
                break;
            }
        }
        if (antiDiagWin) return true;

        // No win found
        return false;
    }

    public boolean isValidPosition(String position) {
        // Check for null or empty input
        if (position == null || position.trim().isEmpty()) {
            return false;
        }

        int movePos;
        try {
            movePos = Integer.parseInt(position);
        } catch (NumberFormatException e) {
            // Not a valid number
            return false;
        }

        // Check if the position is within the board bounds (1 to boardSize*boardSize)
        if (movePos < 1 || movePos > this.boardSize * this.boardSize) {
            return false;
        }

        // Convert 1-based movePos to 0-based array indices
        int row = (movePos - 1) / this.boardSize;
        int col = (movePos - 1) % this.boardSize;

        // Check if the cell is already occupied
        return this.board[row][col] == ' '; // Return true only if the cell is empty
    }

    public boolean isFull() {
        // Iterate through each cell of the board
        for (int i = 0; i < this.boardSize; i++) {
            for (int j = 0; j < this.boardSize; j++) {
                // If any cell is empty (' '), the board is not full
                if (this.board[i][j] == ' ') {
                    return false; // Found an empty cell, so the board is not full
                }
            }
        }
        // If the loop completes, it means no empty cells were found, so the board is full
        return true;
    }
}
