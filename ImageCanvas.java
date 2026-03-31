package optical_character_recognition;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;

public class ImageCanvas extends JPanel {
    public static final int WIDTH = 15; // Number of cells in width
    public static final int HEIGHT = 20; // Number of cells in height
    private final int CELL_SIZE = 20; // Size of each cell in pixels
    public int[][] inputSpace = new int[WIDTH][HEIGHT]; // Matrix to store the drawing (0 = black, 255 = white)

    public ImageCanvas() {
        setPreferredSize(new Dimension(WIDTH * CELL_SIZE, HEIGHT * CELL_SIZE));
        setBackground(Color.WHITE);

        // Initialize the input space to white (255)
        clear();

        // Add mouse listeners for drawing
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                draw(e.getX(), e.getY());
            }
        });

        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                draw(e.getX(), e.getY());
            }
        });
    }

    /**
     * Draws on the canvas and updates the input space matrix.
     */
    private void draw(int x, int y) {
        int cellX = x / CELL_SIZE; // Convert pixel coordinates to grid cell coordinates
        int cellY = y / CELL_SIZE;

        if (cellX >= 0 && cellX < WIDTH && cellY >= 0 && cellY < HEIGHT) {
            inputSpace[cellX][cellY] = 0; // Set to black (0)
            repaint();
        }
    }

    /**
     * Clears the canvas and resets the input space to white (255).
     */
    public void clear() {
        for (int i = 0; i < WIDTH; i++) {
            for (int j = 0; j < HEIGHT; j++) {
                inputSpace[i][j] = 255; // White
            }
        }
        repaint();
    }

    /**
     * Converts the input space to a perceptron-compatible input vector.
     * @return A vector of doubles (0.0 for black, 1.0 for white).
     */
    public java.util.Vector<Double> getInputVector() {
        java.util.Vector<Double> inputVector = new java.util.Vector<>();
        for (int j = 0; j < HEIGHT; j++) {
            for (int i = 0; i < WIDTH; i++) {
                inputVector.add(inputSpace[i][j] == 0 ? 0.0 : 1.0); // Normalize to [0, 1]
            }
        }
        return inputVector;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Draw the grid
        g.setColor(Color.LIGHT_GRAY);
        for (int i = 0; i <= WIDTH; i++) {
            g.drawLine(i * CELL_SIZE, 0, i * CELL_SIZE, HEIGHT * CELL_SIZE);
        }
        for (int i = 0; i <= HEIGHT; i++) {
            g.drawLine(0, i * CELL_SIZE, WIDTH * CELL_SIZE, i * CELL_SIZE);
        }

        // Fill the cells based on input space
        g.setColor(Color.BLACK);
        for (int i = 0; i < WIDTH; i++) {
            for (int j = 0; j < HEIGHT; j++) {
                if (inputSpace[i][j] == 0) { // Black cell
                    g.fillRect(i * CELL_SIZE, j * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                }
            }
        }
    }
}
