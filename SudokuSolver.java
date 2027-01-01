import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;

public class SudokuSolver extends JFrame {

    private JTextField[][] cells = new JTextField[9][9];

    private JButton solveButton;
    private JButton clearButton;
    private JLabel statusLabel;

    public SudokuSolver() {

        setTitle("Sudoku Solver");
        setSize(700, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        createGUI();

        setVisible(true);
    }

    private void createGUI() {

        JPanel mainPanel = new JPanel(new BorderLayout(10, 15));

        mainPanel.setBackground(Color.WHITE);

        mainPanel.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        // Heading

        JLabel title = new JLabel(
                "SUDOKU SOLVER",
                SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 28));

        JLabel instruction = new JLabel(
                "Enter numbers from 1 to 9. Leave empty cells blank.",
                SwingConstants.CENTER
        );

        instruction.setFont(new Font("Arial", Font.PLAIN, 15));

        JPanel heading = new JPanel(new GridLayout(2, 1, 5, 5));

        heading.setBackground(Color.WHITE);

        heading.add(title);
        heading.add(instruction);

        mainPanel.add(heading, BorderLayout.NORTH);

        // Sudoku Grid

        JPanel gridPanel = new JPanel(new GridLayout(9, 9));

        gridPanel.setPreferredSize(new Dimension(495, 495));

        gridPanel.setBackground(Color.BLACK);

        Font cellFont = new Font("Arial", Font.BOLD, 23);

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                JTextField cell = new JTextField();

                cell.setHorizontalAlignment(JTextField.CENTER);

                cell.setFont(cellFont);

                cell.setBackground(Color.WHITE);

                // Allow only one digit from 1 to 9

                cell.setDocument(new javax.swing.text.PlainDocument() {

                    @Override
                    public void insertString(
                            int offset,
                            String str,
                            javax.swing.text.AttributeSet attr)
                            throws javax.swing.text.BadLocationException {

                        if (str == null) {
                            return;
                        }

                        if (str.matches("[1-9]") && getLength() == 0) {

                            super.insertString(offset, str, attr);
                        }
                    }
                });

                // Make 3x3 Sudoku boxes clearly visible

                int top = row % 3 == 0 ? 3 : 1;

                int left = col % 3 == 0 ? 3 : 1;

                int bottom = row == 8 ? 3 : 1;

                int right = col == 8 ? 3 : 1;

                cell.setBorder(new MatteBorder(
                        top,
                        left,
                        bottom,
                        right,
                        Color.BLACK
                ));

                cells[row][col] = cell;

                gridPanel.add(cell);
            }
        }

        JPanel centerPanel = new JPanel(new GridBagLayout());

        centerPanel.setBackground(Color.WHITE);

        centerPanel.add(gridPanel);

        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Buttons

        solveButton = new JButton("Solve Sudoku");

        clearButton = new JButton("Clear Grid");

        solveButton.setFont(new Font("Arial", Font.BOLD, 16));

        clearButton.setFont(new Font("Arial", Font.BOLD, 16));

        solveButton.setPreferredSize(new Dimension(170, 40));

        clearButton.setPreferredSize(new Dimension(140, 40));

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 20, 10)
        );

        buttonPanel.setBackground(Color.WHITE);

        buttonPanel.add(solveButton);

        buttonPanel.add(clearButton);

        // Status Message

        statusLabel = new JLabel(
                "Enter a Sudoku puzzle to begin.",
                SwingConstants.CENTER
        );

        statusLabel.setFont(new Font("Arial", Font.BOLD, 14));

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.setBackground(Color.WHITE);

        bottomPanel.add(buttonPanel, BorderLayout.NORTH);

        bottomPanel.add(statusLabel, BorderLayout.SOUTH);

        mainPanel.add(bottomPanel, BorderLayout.SOUTH);

        add(mainPanel);

        // Button Actions

        solveButton.addActionListener(e -> solvePuzzle());

        clearButton.addActionListener(e -> clearGrid());
    }

    // Read and solve the Sudoku puzzle

    private void solvePuzzle() {

        int[][] board = new int[9][9];

        // Read user input

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                String value = cells[row][col].getText().trim();

                board[row][col] = value.isEmpty()
                        ? 0
                        : Integer.parseInt(value);
            }
        }

        // Validate Sudoku

        if (!isValidBoard(board)) {

            statusLabel.setText(
                    "Invalid puzzle! Duplicate numbers found."
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Duplicate numbers found in a row, column or 3x3 box.",
                    "Invalid Sudoku",
                    JOptionPane.ERROR_MESSAGE
            );

            return;
        }

        // Solve puzzle using backtracking

        if (solve(board)) {

            // Display solved puzzle

            for (int row = 0; row < 9; row++) {

                for (int col = 0; col < 9; col++) {

                    cells[row][col].setText(
                            String.valueOf(board[row][col])
                    );
                }
            }

            statusLabel.setText(
                    "Sudoku solved successfully!"
            );

            JOptionPane.showMessageDialog(
                    this,
                    "Congratulations! Sudoku solved successfully!",
                    "Success",
                    JOptionPane.INFORMATION_MESSAGE
            );

        } else {

            statusLabel.setText(
                    "No solution exists for this puzzle."
            );

            JOptionPane.showMessageDialog(
                    this,
                    "This Sudoku puzzle has no solution.",
                    "Unsolvable Puzzle",
                    JOptionPane.WARNING_MESSAGE
            );
        }
    }

    // Check whether the initial Sudoku is valid

    private boolean isValidBoard(int[][] board) {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                int num = board[row][col];

                if (num != 0) {

                    board[row][col] = 0;

                    boolean safe = isSafe(board, row, col, num);

                    board[row][col] = num;

                    if (!safe) {

                        return false;
                    }
                }
            }
        }

        return true;
    }

    // Backtracking algorithm

    private boolean solve(int[][] board) {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                if (board[row][col] == 0) {

                    for (int num = 1; num <= 9; num++) {

                        if (isSafe(board, row, col, num)) {

                            board[row][col] = num;

                            if (solve(board)) {

                                return true;
                            }

                            // Backtrack

                            board[row][col] = 0;
                        }
                    }

                    return false;
                }
            }
        }

        return true;
    }

    // Check row, column and 3x3 box

    private boolean isSafe(
            int[][] board,
            int row,
            int col,
            int num) {

        // Check row and column

        for (int i = 0; i < 9; i++) {

            if (board[row][i] == num ||
                    board[i][col] == num) {

                return false;
            }
        }

        // Check 3x3 box

        int startRow = row - row % 3;

        int startCol = col - col % 3;

        for (int i = 0; i < 3; i++) {

            for (int j = 0; j < 3; j++) {

                if (board[startRow + i][startCol + j] == num) {

                    return false;
                }
            }
        }

        return true;
    }

    // Clear Sudoku grid

    private void clearGrid() {

        for (int row = 0; row < 9; row++) {

            for (int col = 0; col < 9; col++) {

                cells[row][col].setText("");
            }
        }

        statusLabel.setText(
                "Grid cleared. Enter a new puzzle."
        );
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            new SudokuSolver();

        });
    }
}