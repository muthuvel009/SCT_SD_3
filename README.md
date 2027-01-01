# SCT_SD_3 - Sudoku Solver

## SkillCraft Technology Software Development Internship

**Intern Name:** R S Muthuvel  
**Intern ID:** SCT/JAN27/0209  
**Program:** Software Development  
**Task:** Task 03 - Sudoku Solver  
**Programming Language:** Java 25.0.4 LTS  
**GUI Framework:** Java Swing  

## Project Description

Sudoku Solver is an interactive desktop application developed using Java Swing.

The application allows users to enter an unsolved 9×9 Sudoku puzzle and automatically solve it using the Backtracking Algorithm.

Users can enter numbers from 1 to 9, leave empty cells blank, and click the Solve Sudoku button to generate the completed puzzle.

## Features

- Interactive 9×9 Sudoku grid.
- User-driven puzzle input.
- Automatic Sudoku solving.
- Backtracking algorithm.
- Row, column and 3×3 box validation.
- Duplicate number detection.
- Unsolvable puzzle detection.
- Clear Grid functionality.
- User-friendly graphical interface.

## Technologies Used

- Java 25.0.4 LTS
- Java Swing
- Visual Studio Code
- Git
- GitHub

## Algorithm Used

**Backtracking Algorithm**

The application searches for empty cells and attempts to insert numbers from 1 to 9.

It checks whether each number satisfies Sudoku rules.

If a number creates a conflict, the algorithm removes it and tries another number.

This process continues until the puzzle is solved or no valid solution exists.

## How to Run

### 1. Clone the repository

```bash
git clone https://github.com/muthuvel009/SCT_SD_3.git
```

### 2. Navigate to the project folder

```bash
cd SCT_SD_3
```

### 3. Compile the Java program

```bash
javac SudokuSolver.java
```

### 4. Run the application

```bash
java SudokuSolver
```

## Project Files

- `SudokuSolver.java` - Main Java application.
- `README.md` - Project documentation.
- `.gitignore` - Excludes compiled Java files.

## Internship Information

Developed as Task 03 of the SkillCraft Technology Software Development Internship.

**GitHub:** https://github.com/muthuvel009