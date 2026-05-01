package com.example.gaminghub;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridLayout;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Mss2 extends AppCompatActivity implements View.OnClickListener {

    private GridLayout sudokuGrid;
    private EditText[][] cells = new EditText[9][9];
    private int[][] board = new int[9][9];
    private boolean[][] userEntered = new boolean[9][9];

    private EditText currentlySelectedCell = null;
    private int currentRow = -1; // To track the current row of the selected cell
    private int currentCol = -1; // To track the current col of the selected cell

    private final int TAP_SELECTION_COLOR = Color.parseColor("#dcebf9");
    private final int USER_INPUT_BACKGROUND_COLOR = Color.parseColor("#e6e0e1");
    private final int DEFAULT_TEXT_COLOR = Color.BLACK;
    private final int DEFAULT_CELL_BACKGROUND = Color.WHITE;

    // Keypad Buttons
    Button button0, button1, button2, button3, button4, button5, button6, button7, button8, button9,
            buttonUp, buttonDown, buttonLeft, buttonRight, buttonErase;
    Button buttonSolve, buttonClear, ssbackbtn2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_mss2);

        sudokuGrid = findViewById(R.id.sudokuGrid);

        initializeKeypadButtons();
        setKeypadButtonListeners();

        createSudokuGridUI(); // This will create the EditText cells

        ssbackbtn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Mss2.this, MainActivity2.class);
                startActivity(intent);
            }
        });

        // Initially, no cell is selected, so disable number/erase if you want
        // Or select the first cell by default:
        if (cells.length > 0 && cells[0].length > 0) {
            // cells[0][0].requestFocus(); // Optionally select the first cell
        }
    }

    private void initializeKeypadButtons() {
        button0 = findViewById(R.id.button0);
        button1 = findViewById(R.id.button1);
        button2 = findViewById(R.id.button2);
        button3 = findViewById(R.id.button3);
        button4 = findViewById(R.id.button4);
        button5 = findViewById(R.id.button5);
        button6 = findViewById(R.id.button6);
        button7 = findViewById(R.id.button7);
        button8 = findViewById(R.id.button8);
        button9 = findViewById(R.id.button9);

        buttonErase = findViewById(R.id.buttonErase);
        buttonSolve = findViewById(R.id.buttonSolve);
        buttonClear = findViewById(R.id.buttonClear);
        ssbackbtn2 = findViewById(R.id.ssbackbtn2);

        buttonUp = findViewById(R.id.buttonUp);
        buttonDown = findViewById(R.id.buttonDown);
        buttonLeft = findViewById(R.id.buttonLeft);
        buttonRight = findViewById(R.id.buttonRight);
    }

    private void setKeypadButtonListeners() {
        button0.setOnClickListener(this);
        button1.setOnClickListener(this);
        button2.setOnClickListener(this);
        button3.setOnClickListener(this);
        button4.setOnClickListener(this);
        button5.setOnClickListener(this);
        button6.setOnClickListener(this);
        button7.setOnClickListener(this);
        button8.setOnClickListener(this);
        button9.setOnClickListener(this);

        buttonErase.setOnClickListener(this);
        buttonSolve.setOnClickListener(this);
        buttonClear.setOnClickListener(this);

        buttonUp.setOnClickListener(this);
        buttonDown.setOnClickListener(this);
        buttonLeft.setOnClickListener(this);
        buttonRight.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.button0) handleNumberInput("0");
        else if (id == R.id.button1) handleNumberInput("1");
        else if (id == R.id.button2) handleNumberInput("2");
        else if (id == R.id.button3) handleNumberInput("3");
        else if (id == R.id.button4) handleNumberInput("4");
        else if (id == R.id.button5) handleNumberInput("5");
        else if (id == R.id.button6) handleNumberInput("6");
        else if (id == R.id.button7) handleNumberInput("7");
        else if (id == R.id.button8) handleNumberInput("8");
        else if (id == R.id.button9) handleNumberInput("9");
        else if (id == R.id.buttonErase) handleErase();
        else if (id == R.id.buttonSolve) solveSudokuAction();
        else if (id == R.id.buttonClear) clearBoardAndUI();
        else if (id == R.id.buttonUp) moveSelection(-1, 0);
        else if (id == R.id.buttonDown) moveSelection(1, 0);
        else if (id == R.id.buttonLeft) moveSelection(0, -1);
        else if (id == R.id.buttonRight) moveSelection(0, 1);
    }

    private void handleNumberInput(String number) {
        if (currentlySelectedCell != null) {
            currentlySelectedCell.setText(number);
        } else {
            Toast.makeText(this, "Please select a cell first.", Toast.LENGTH_SHORT).show();
        }
    }

    private void handleErase() {
        if (currentlySelectedCell != null) {
            currentlySelectedCell.setText("");
        } else {
            Toast.makeText(this, "Please select a cell first.", Toast.LENGTH_SHORT).show();
        }
    }

    private void solveSudokuAction() {
        // Deselect any cell before solving to remove highlight
        if (currentlySelectedCell != null) {
            // Revert tap selection, but preserve user input background if any
            if (userEntered[getRowFromView(currentlySelectedCell)][getColFromView(currentlySelectedCell)]) {
                currentlySelectedCell.setBackgroundColor(USER_INPUT_BACKGROUND_COLOR);
            } else {
                currentlySelectedCell.setBackgroundColor(DEFAULT_CELL_BACKGROUND);
            }
            if (currentlySelectedCell.getText().toString().isEmpty()) {
                currentlySelectedCell.setTypeface(Typeface.DEFAULT);
            }
        }


        if (readBoardFromUI(false)) { // Read board without marking as user input for solving
            if (solveSudoku(0, 0)) { // board is now the solved board
                updateUIToShowSolution();
                Toast.makeText(this, "Sudoku Solved!", Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(this, "No solution found for this puzzle.", Toast.LENGTH_LONG).show();
            }
        }
    }


    private void clearBoardAndUI() { // Renamed
        if (currentlySelectedCell != null) {
            currentlySelectedCell.setBackgroundColor(DEFAULT_CELL_BACKGROUND); // Reset tap selection
            currentlySelectedCell = null;
        }
        currentRow = -1;
        currentCol = -1;

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j].setText("");
                cells[i][j].setTextColor(DEFAULT_TEXT_COLOR);
                cells[i][j].setTypeface(Typeface.DEFAULT);
                cells[i][j].setBackgroundColor(DEFAULT_CELL_BACKGROUND);
                board[i][j] = 0;
                userEntered[i][j] = false;
            }
        }
    }

    private void moveSelection(int rowDelta, int colDelta) {
        if (currentlySelectedCell == null && cells.length > 0 && cells[0].length > 0) {
            // If nothing is selected, and grid exists, select the first cell (0,0) as a starting point.
            cells[0][0].requestFocus();
            // The onFocusChangeListener will set currentlySelectedCell, currentRow, and currentCol.
            return;
        }

        if (currentRow == -1 || currentCol == -1) {
            // Optionally, select the first cell again or do nothing.
            if (cells.length > 0 && cells[0].length > 0) cells[0][0].requestFocus();
            return;
        }

        int newRow = currentRow + rowDelta;
        int newCol = currentCol + colDelta;

        // Boundary checks for the 9x9 grid
        if (newRow >= 0 && newRow < 9 && newCol >= 0 && newCol < 9) {
            // Request focus for the new cell.
            cells[newRow][newCol].requestFocus();
        }
    }


    private int getRowFromView(View view) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (cells[r][c] == view) return r;
            }
        }
        return -1;
    }

    private int getColFromView(View view) {
        for (int r = 0; r < 9; r++) {
            for (int c = 0; c < 9; c++) {
                if (cells[r][c] == view) return c;
            }
        }
        return -1; // Should ideally not happen if view is a cell
    }


    private void createSudokuGridUI() {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                final EditText cell = new EditText(this);
                cells[i][j] = cell;
                userEntered[i][j] = false;

                cell.setShowSoftInputOnFocus(false);

                int cellSize = (int) (getResources().getDisplayMetrics().density * 35);
                GridLayout.LayoutParams params = new GridLayout.LayoutParams();
                params.width = cellSize;
                params.height = cellSize;
                params.setMargins(1, 1, 1, 1); // Thin lines
                if ((i + 1) % 3 == 0 && i != 8) params.bottomMargin = 5; // Thicker block lines
                if ((j + 1) % 3 == 0 && j != 8) params.rightMargin = 5; // Thicker block lines
                cell.setLayoutParams(params);

                cell.setGravity(Gravity.CENTER);
                cell.setFilters(new InputFilter[]{new InputFilter.LengthFilter(1)});
                cell.setTextSize(12);
                cell.setBackgroundColor(DEFAULT_CELL_BACKGROUND);
                cell.setTextColor(DEFAULT_TEXT_COLOR);
                cell.setTypeface(Typeface.DEFAULT);

                final int row = i;
                final int col = j;

                cell.setOnFocusChangeListener((v, hasFocus) -> {
                    EditText currentCellView = (EditText) v;
                    if (hasFocus) {
                        if (currentlySelectedCell != null && currentlySelectedCell != currentCellView) {
                            if (userEntered[getRowFromView(currentlySelectedCell)][getColFromView(currentlySelectedCell)]) {
                                currentlySelectedCell.setBackgroundColor(USER_INPUT_BACKGROUND_COLOR);
                            } else {
                                currentlySelectedCell.setBackgroundColor(DEFAULT_CELL_BACKGROUND);
                            }
                        }
                        currentCellView.setBackgroundColor(TAP_SELECTION_COLOR);
                        currentlySelectedCell = currentCellView;
                        currentRow = row; // Update current row
                        currentCol = col; // Update current col
                    } else {
                        // When focus is lost, cell reverts to its persistent background
                        if (userEntered[row][col]) {
                            currentCellView.setBackgroundColor(USER_INPUT_BACKGROUND_COLOR);
                        } else {
                            currentCellView.setBackgroundColor(DEFAULT_CELL_BACKGROUND);
                        }
                        // If this cell was the 'currentlySelectedCell' and it loses focus to a non-grid element
                        if(currentlySelectedCell == currentCellView){
                        }
                    }
                });

                cell.addTextChangedListener(new TextWatcher() {
                    @Override
                    public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

                    @Override
                    public void onTextChanged(CharSequence s, int start, int before, int count) {
                        cell.setTextColor(DEFAULT_TEXT_COLOR); // Ensure black text

                        if (s.length() > 0) {
                            cell.setTypeface(Typeface.DEFAULT_BOLD);
                            userEntered[row][col] = true;
                            if (cell.hasFocus()) { // If focused, it should have the tap selection color
                                cell.setBackgroundColor(TAP_SELECTION_COLOR);
                            } else { // If text set programmatically while not focused
                                cell.setBackgroundColor(USER_INPUT_BACKGROUND_COLOR);
                            }
                        } else {
                            userEntered[row][col] = false;
                            cell.setTypeface(Typeface.DEFAULT);
                            if (cell.hasFocus()) {
                                cell.setBackgroundColor(TAP_SELECTION_COLOR);
                            } else {
                                cell.setBackgroundColor(DEFAULT_CELL_BACKGROUND);
                            }
                        }
                    }

                    @Override
                    public void afterTextChanged(Editable s) { }
                });
                sudokuGrid.addView(cell);
            }
        }
    }


    private boolean readBoardFromUI(boolean markAsUserInputForPreFill) {

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                String text = cells[i][j].getText().toString();
                try {
                    int value = text.isEmpty() ? 0 : Integer.parseInt(text);
                    if (value < 0 || value > 9) { // Sudoku numbers are 1-9, 0 means empty
                        Toast.makeText(this, "Invalid input: Only 1-9 or empty allowed.", Toast.LENGTH_SHORT).show();
                        cells[i][j].requestFocus(); // Focus the problematic cell
                        return false;
                    }
                    board[i][j] = value;

                    if (markAsUserInputForPreFill && !text.isEmpty()) {
                        userEntered[i][j] = true;
                        // Styling for pre-fill should match user input
                        cells[i][j].setTextColor(DEFAULT_TEXT_COLOR);
                        cells[i][j].setTypeface(Typeface.DEFAULT_BOLD);
                        cells[i][j].setBackgroundColor(USER_INPUT_BACKGROUND_COLOR);
                    } else if (text.isEmpty() && !markAsUserInputForPreFill) { // If cell cleared by user
                        userEntered[i][j] = false;
                    }

                } catch (NumberFormatException e) {
                    Toast.makeText(this, "Invalid input. Please enter numbers only.", Toast.LENGTH_SHORT).show();
                    cells[i][j].requestFocus();
                    return false;
                }
            }
        }
        return true;
    }

    private void updateUIToShowSolution() {

        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                cells[i][j].setTextColor(DEFAULT_TEXT_COLOR); // All numbers are black

                if (userEntered[i][j]) { // User entered this number
                    // Ensure it's correctly displayed if it was part of a valid puzzle
                    cells[i][j].setText(String.valueOf(board[i][j]));
                    cells[i][j].setTypeface(Typeface.DEFAULT_BOLD);
                    cells[i][j].setBackgroundColor(USER_INPUT_BACKGROUND_COLOR);
                } else if (board[i][j] != 0) {
                    cells[i][j].setText(String.valueOf(board[i][j]));
                    cells[i][j].setTypeface(Typeface.DEFAULT); // Normal style for solver
                    cells[i][j].setBackgroundColor(DEFAULT_CELL_BACKGROUND);
                } else {
                    cells[i][j].setText("");
                    cells[i][j].setTypeface(Typeface.DEFAULT);
                    cells[i][j].setBackgroundColor(DEFAULT_CELL_BACKGROUND);
                }
            }
        }
    }


    // --- SUDOKU SOLVER (BACKTRACKING ALGORITHM) ---
    private boolean solveSudoku(int row, int col) {
        if (row == 9) { // Reached end of the board
            return true; // Puzzle solved
        }

        // Calculate next cell coordinates
        int nextRow = (col == 8) ? row + 1 : row;
        int nextCol = (col == 8) ? 0 : col + 1;

        // If the current cell is already filled (either by user or pre-filled puzzle number)
        if (board[row][col] != 0) { // This value comes from readBoardFromUI
            return solveSudoku(nextRow, nextCol);
        }

        // Try filling the current empty cell with numbers 1-9
        for (int num = 1; num <= 9; num++) {
            if (isSafe(row, col, num)) {
                board[row][col] = num; // Place the number (this is a solver's move)
                // userEntered[row][col] remains false for solver's numbers

                if (solveSudoku(nextRow, nextCol)) {
                    return true; // If successful, propagate true up the call stack
                }

                board[row][col] = 0; // Backtrack: reset cell if this path didn't lead to a solution
            }
        }
        return false; // No number from 1-9 works in this cell for a solution
    }


    private boolean isSafe(int row, int col, int num) {
        // Check row for the number
        for (int c = 0; c < 9; c++) {
            if (board[row][c] == num) {
                return false;
            }
        }
        // Check column for the number
        for (int r = 0; r < 9; r++) {
            if (board[r][col] == num) {
                return false;
            }
        }
        // Check 3x3 subgrid for the number
        int boxRowStart = (row/3)*3;
        int boxColStart = (col/3)*3;
        for (int r = boxRowStart; r < boxRowStart + 3; r++) {
            for (int c = boxColStart; c < boxColStart + 3; c++) {
                if (board[r][c] == num) {
                    return false;
                }
            }
        }
        return true; // Number is safe to place
    }
}















