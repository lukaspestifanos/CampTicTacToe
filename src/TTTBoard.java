package lab07b_oopttt;

/**
 * TTTBoard - encapsulates the 3x3 game board and all game logic.
 * Responsibilities: track markers, check win/draw, reset board.
 * Collaborators: TTTGame
 */
public class TTTBoard {

    public static final int SIZE = 3;
    private char[][] board;

    public TTTBoard() {
        board = new char[SIZE][SIZE];
        reset();
    }

    /** Place a marker at the given position. Returns false if cell is occupied. */
    public boolean placeMarker(int row, int col, char marker) {
        if (board[row][col] != ' ') return false;
        board[row][col] = marker;
        return true;
    }

    /** Returns the marker at a position. */
    public char getMarker(int row, int col) {
        return board[row][col];
    }

    /** Check if the given marker has won. */
    public boolean checkWin(char marker) {
        // Rows
        for (int r = 0; r < SIZE; r++) {
            if (board[r][0] == marker && board[r][1] == marker && board[r][2] == marker)
                return true;
        }
        // Cols
        for (int c = 0; c < SIZE; c++) {
            if (board[0][c] == marker && board[1][c] == marker && board[2][c] == marker)
                return true;
        }
        // Diagonals
        if (board[0][0] == marker && board[1][1] == marker && board[2][2] == marker)
            return true;
        if (board[0][2] == marker && board[1][1] == marker && board[2][0] == marker)
            return true;
        return false;
    }

    /** Check if the board is full (draw condition). */
    public boolean isFull() {
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                if (board[r][c] == ' ') return false;
        return true;
    }

    /** Reset all cells to empty. */
    public void reset() {
        for (int r = 0; r < SIZE; r++)
            for (int c = 0; c < SIZE; c++)
                board[r][c] = ' ';
    }

    /** Returns a string representation for debugging. */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < SIZE; r++) {
            for (int c = 0; c < SIZE; c++) {
                sb.append(board[r][c]);
                if (c < SIZE - 1) sb.append("|");
            }
            sb.append("\n");
            if (r < SIZE - 1) sb.append("-+-+-\n");
        }
        return sb.toString();
    }
}