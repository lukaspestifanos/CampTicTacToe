package lab07b_oopttt;

/**
 * TTTGame - manages game state: current player, turn tracking, win/draw detection.
 * Responsibilities: track whose turn it is, process a move, detect end conditions.
 * Collaborators: TTTBoard, TTTFrame
 */
public class TTTGame {

    private TTTBoard board;
    private char currentPlayer;
    private boolean gameOver;
    private int xWins;
    private int oWins;
    private int draws;

    public TTTGame() {
        board = new TTTBoard();
        xWins = 0;
        oWins = 0;
        draws = 0;
        startNewGame();
    }

    /** Starts (or restarts) a game, resetting board and setting X to go first. */
    public void startNewGame() {
        board.reset();
        currentPlayer = 'X';
        gameOver = false;
    }

    /**
     * Process a move at (row, col).
     * Returns: "WIN", "DRAW", "CONTINUE", or "INVALID"
     */
    public String processMove(int row, int col) {
        if (gameOver) return "INVALID";
        if (!board.placeMarker(row, col, currentPlayer)) return "INVALID";

        if (board.checkWin(currentPlayer)) {
            gameOver = true;
            if (currentPlayer == 'X') xWins++;
            else oWins++;
            return "WIN";
        }
        if (board.isFull()) {
            gameOver = true;
            draws++;
            return "DRAW";
        }
        // Switch player
        currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
        return "CONTINUE";
    }

    public char getCurrentPlayer() { return currentPlayer; }
    public TTTBoard getBoard() { return board; }
    public boolean isGameOver() { return gameOver; }
    public int getXWins() { return xWins; }
    public int getOWins() { return oWins; }
    public int getDraws() { return draws; }
}