package lab07b_oopttt;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

/**
 * TTTFrame - the main application window (subclasses JFrame).
 * Responsibilities: build GUI, handle button events, update display, delegate to TTTGame.
 * Collaborators: TTTGame, TTTTileButton
 */
public class TTTFrame extends JFrame implements ActionListener {

    private TTTGame game;
    private TTTTileButton[][] tiles;
    private JLabel statusLabel;
    private JLabel scoreLabel;
    private JButton newGameButton;

    public TTTFrame() {
        super("Tic Tac Toe - OOP Edition");
        game = new TTTGame();
        tiles = new TTTTileButton[TTTBoard.SIZE][TTTBoard.SIZE];

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        getContentPane().setBackground(new Color(240, 240, 240));

        add(buildTopPanel(), BorderLayout.NORTH);
        add(buildBoardPanel(), BorderLayout.CENTER);
        add(buildBottomPanel(), BorderLayout.SOUTH);

        pack();
        setResizable(false);
        setLocationRelativeTo(null);
        setVisible(true);

        updateStatus();
    }

    private JPanel buildTopPanel() {
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(new Color(30, 30, 60));
        top.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel title = new JLabel("Tic Tac Toe", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(Color.WHITE);

        statusLabel = new JLabel("Player X's turn", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 16));
        statusLabel.setForeground(new Color(180, 220, 255));

        top.add(title, BorderLayout.NORTH);
        top.add(statusLabel, BorderLayout.SOUTH);
        return top;
    }

    private JPanel buildBoardPanel() {
        JPanel boardPanel = new JPanel(new GridLayout(TTTBoard.SIZE, TTTBoard.SIZE, 5, 5));
        boardPanel.setBackground(new Color(30, 30, 60));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        for (int r = 0; r < TTTBoard.SIZE; r++) {
            for (int c = 0; c < TTTBoard.SIZE; c++) {
                tiles[r][c] = new TTTTileButton(r, c);
                tiles[r][c].addActionListener(this);
                boardPanel.add(tiles[r][c]);
            }
        }
        return boardPanel;
    }

    private JPanel buildBottomPanel() {
        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.setBackground(new Color(240, 240, 240));
        bottom.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));

        scoreLabel = new JLabel("X: 0  |  O: 0  |  Draws: 0", SwingConstants.CENTER);
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 14));

        newGameButton = new JButton("New Game");
        newGameButton.setFont(new Font("Arial", Font.BOLD, 14));
        newGameButton.setBackground(new Color(30, 30, 60));
        newGameButton.setForeground(Color.WHITE);
        newGameButton.setFocusPainted(false);
        newGameButton.addActionListener(e -> resetGame());

        bottom.add(scoreLabel, BorderLayout.CENTER);
        bottom.add(newGameButton, BorderLayout.SOUTH);
        return bottom;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!(e.getSource() instanceof TTTTileButton)) return;
        TTTTileButton btn = (TTTTileButton) e.getSource();
        String result = game.processMove(btn.getRow(), btn.getCol());

        switch (result) {
            case "WIN":
                btn.setMarker(game.getBoard().getMarker(btn.getRow(), btn.getCol()));
                syncTiles();
                statusLabel.setText("Player " + game.getCurrentPlayer() + " wins! 🎉");
                disableAllTiles();
                updateScore();
                break;
            case "DRAW":
                syncTiles();
                statusLabel.setText("It's a draw!");
                updateScore();
                break;
            case "CONTINUE":
                syncTiles();
                updateStatus();
                break;
            default:
                break;
        }
    }

    private void syncTiles() {
        TTTBoard board = game.getBoard();
        for (int r = 0; r < TTTBoard.SIZE; r++) {
            for (int c = 0; c < TTTBoard.SIZE; c++) {
                char m = board.getMarker(r, c);
                if (m != ' ' && tiles[r][c].isEmpty()) {
                    tiles[r][c].setMarker(m);
                }
            }
        }
    }

    private void disableAllTiles() {
        for (int r = 0; r < TTTBoard.SIZE; r++)
            for (int c = 0; c < TTTBoard.SIZE; c++)
                tiles[r][c].setEnabled(false);
    }

    private void updateStatus() {
        statusLabel.setText("Player " + game.getCurrentPlayer() + "'s turn");
    }

    private void updateScore() {
        scoreLabel.setText("X: " + game.getXWins() + "  |  O: " + game.getOWins() +
                "  |  Draws: " + game.getDraws());
    }

    private void resetGame() {
        game.startNewGame();
        for (int r = 0; r < TTTBoard.SIZE; r++)
            for (int c = 0; c < TTTBoard.SIZE; c++)
                tiles[r][c].reset();
        updateStatus();
        updateScore();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TTTFrame());
    }
}