<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #37 — Sudoku Solver

### *Backtracking · Array, Hash Table, Backtracking, Matrix, Algorithm X, Dancing Links*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#37** | 🔴 Hard | Array, Hash Table, Backtracking, Matrix, Algorithm X, Dancing Links | [`Solution0037_SudokuSolver_Approach1.java`](./Solution0037_SudokuSolver_Approach1.java) · [`Solution0037_SudokuSolver_Approach2.java`](./Solution0037_SudokuSolver_Approach2.java) | [Open Problem](https://leetcode.com/problems/sudoku-solver/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Write a program to solve a Sudoku puzzle by filling the empty cells.

A sudoku solution must satisfy **all of the following rules** :

  1. Each of the digits `1-9` must occur exactly once in each row.
  2. Each of the digits `1-9` must occur exactly once in each column.
  3. Each of the digits `1-9` must occur exactly once in each of the 9 `3x3` sub-boxes of the grid.



The `'.'` character indicates empty cells.

**Example 1:**

![](./images/lc_0037_sudoku_solver_img1.png)
    
    
    **Input:** board = [["5","3",".",".","7",".",".",".","."],["6",".",".","1","9","5",".",".","."],[".","9","8",".",".",".",".","6","."],["8",".",".",".","6",".",".",".","3"],["4",".",".","8",".","3",".",".","1"],["7",".",".",".","2",".",".",".","6"],[".","6",".",".",".",".","2","8","."],[".",".",".","4","1","9",".",".","5"],[".",".",".",".","8",".",".","7","9"]]
    **Output:** [["5","3","4","6","7","8","9","1","2"],["6","7","2","1","9","5","3","4","8"],["1","9","8","3","4","2","5","6","7"],["8","5","9","7","6","1","4","2","3"],["4","2","6","8","5","3","7","9","1"],["7","1","3","9","2","4","8","5","6"],["9","6","1","5","3","7","2","8","4"],["2","8","7","4","1","9","6","3","5"],["3","4","5","2","8","6","1","7","9"]]
    **Explanation:** The input board is shown above and the only valid solution is shown below:
    
    ![](./images/lc_0037_sudoku_solver_img2.png)
    

**Constraints:**

  * `board.length == 9`
  * `board[i].length == 9`
  * `board[i][j]` is a digit or `'.'`.
  * It is **guaranteed** that the input board has only one solution.

---

## ☕ Java Solutions

### 💡 Approach 1: LeetCode Editorial || Sudoku Solver || 0ms Beats 100% — [`Solution0037_SudokuSolver_Approach1.java`](./Solution0037_SudokuSolver_Approach1.java)

#### 📝 Explanation

**Solution**

---

---

>Constraints propagation: no more $1$'s in $row[0]$, $columns[2]$, and $boxes[0]$

---
> The second one is called $bactracking$

---

---

---

**Implementation**

---

---

**Thanks for reading! Here's the 100% Approach**

**Please UPVOTE**

_Explanation source: [original post](https://leetcode.com/problems/sudoku-solver/solutions/7139970/)_

```java
import java.util.*;

public class Solution0037_SudokuSolver_Approach1 {
    int n = 3;
    int N = n * n;
    int[][] rows = new int[N][N + 1];
    int[][] columns = new int[N][N + 1];
    int[][] boxes = new int[N][N + 1];
    char[][] board;
    boolean sudokuSolved = false;

    public boolean couldPlace(int d, int row, int col) {
        int idx = (row / n) * n + col / n;
        return rows[row][d] + columns[col][d] + boxes[idx][d] == 0;
    }

    public void placeNumber(int d, int row, int col) {
        int idx = (row / n) * n + col / n;
        rows[row][d]++;
        columns[col][d]++;
        boxes[idx][d]++;
        board[row][col] = (char)(d + '0');
    }

    public void removeNumber(int d, int row, int col) {
        int idx = (row / n) * n + col / n;
        rows[row][d]--;
        columns[col][d]--;
        boxes[idx][d]--;
        board[row][col] = '.';
    }

    public void placeNextNumbers(int row, int col) {
        if (row == N - 1 && col == N - 1) sudokuSolved = true;
        else if (col == N - 1) backtrack(row + 1, 0);
        else backtrack(row, col + 1);
    }

    public void backtrack(int row, int col) {
        if (board[row][col] == '.') {
            for (int d = 1; d <= 9; d++) {
                if (couldPlace(d, row, col)) {
                    placeNumber(d, row, col);
                    placeNextNumbers(row, col);
                    if (!sudokuSolved) removeNumber(d, row, col);
                }
            }
        } else placeNextNumbers(row, col);
    }

    public void solveSudoku(char[][] board) {
        this.board = board;
        for (int i = 0; i < N; i++)
            for (int j = 0; j < N; j++)
                if (board[i][j] != '.') placeNumber(Character.getNumericValue(board[i][j]), i, j);
        backtrack(0, 0);
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0037_SudokuSolver_Approach2.java`](./Solution0037_SudokuSolver_Approach2.java)

```java
import java.util.*;

//this problem is easier than it looks
//mix of search a 2d matrix and valid sudoku

public class Solution0037_SudokuSolver_Approach2 {

    public void solveSudoku(char[][] board) {
        solve(board);
    }

    public boolean solve(char[][] board) {
        //traverse the complete sudoku and look for empty value
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                //look for '.' (empty block)
                if (board[i][j] == '.') {
                    //try filling all values
                    for (char c = '1'; c <= '9'; c++) {
                        //check if we can put that value at that place
                        //we will have a function for this which will check all the
                        //three conditions for a valid sudoku
                        if (isValid(board, i, j, c)) {
                            board[i][j] = c;
                            //check whether the new board is solvable and just return true if it is
                            //so, we can just have only one sudoku combination.
                            //else backtrack, i.e., make it '.' again.
                            if (solve(board)) return true; else board[i][j] =
                                '.';
                        }
                    }
                    //if the board[i][j] is empty and we checked all values and
                    //nothing from '0' to '9' can be added then return false
                    //as this is unsolvable
                    return false;
                }
            }
        }
        return true;
    }

    public boolean isValid(char[][] board, int row, int col, char c) {
        for (int i = 0; i < 9; i++) {
            //row check
            if (board[row][i] == c) return false;
            //col check
            if (board[i][col] == c) return false;
            //boxes check
            //for this draw a sudoku and see by marking boxes and choosing a random postion
            //this is hard to explain but try this one
            //you'll get to the formula by yourself
            if (
                board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == c
            ) return false;
        }
        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0037_SudokuSolver_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0037_sudoku_solver/java/Solution0037_SudokuSolver_Approach1Test.java)
- [`Solution0037_SudokuSolver_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_0037_sudoku_solver/java/Solution0037_SudokuSolver_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
