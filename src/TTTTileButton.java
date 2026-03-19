package lab07b_oopttt;

import javax.swing.JButton;
import java.awt.Font;
import java.awt.Color;
import java.awt.Dimension;

/**
 * TTTTileButton - a subclassed JButton representing a single Tic Tac Toe tile.
 * Stores row/col position and current marker ('X', 'O', or ' ').
 */
public class TTTTileButton extends JButton {

    private int row;
    private int col;
    private char marker;

    public TTTTileButton(int row, int col) {
        this.row = row;
        this.col = col;
        this.marker = ' ';
        setFont(new Font("Arial", Font.BOLD, 48));
        setFocusPainted(false);
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(120, 120));
        setText(" ");
    }

    public int getRow() { return row; }
    public int getCol() { return col; }
    public char getMarker() { return marker; }

    public void setMarker(char marker) {
        this.marker = marker;
        setText(String.valueOf(marker));
        if (marker == 'X') {
            setForeground(new Color(0, 102, 204));
        } else if (marker == 'O') {
            setForeground(new Color(204, 0, 0));
        }
        setEnabled(false);
    }

    public boolean isEmpty() {
        return marker == ' ';
    }

    public void reset() {
        marker = ' ';
        setText(" ");
        setEnabled(true);
        setForeground(Color.BLACK);
        setBackground(Color.WHITE);
    }
}