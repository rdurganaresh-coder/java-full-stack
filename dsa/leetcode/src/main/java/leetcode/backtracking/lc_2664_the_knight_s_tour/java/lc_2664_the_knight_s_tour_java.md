<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2664 — The Knight’s Tour

### *Backtracking · Array, Backtracking, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2664** | 🟡 Medium | Array, Backtracking, Matrix | [`Solution2664_TheKnightSTour_Approach1.java`](./Solution2664_TheKnightSTour_Approach1.java) · [`Solution2664_TheKnightSTour_Approach2.java`](./Solution2664_TheKnightSTour_Approach2.java) | [Open Problem](https://leetcode.com/problems/the-knights-tour/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/the-knights-tour/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2664_TheKnightSTour_Approach1.java`](./Solution2664_TheKnightSTour_Approach1.java)

```java
import java.util.*;

public class Solution2664_TheKnightSTour_Approach1 {

    public int[][] tourOfKnight(int m, int n, int r, int c) {
        int[][] chessboard = new int[m][n];

        chessboard[r][c] = -1;

        // Start the recursive solving process
        solveKnightsTour(m, n, r, c, chessboard, 1);

        chessboard[r][c] = 0;

        return chessboard;
    }

    private boolean solveKnightsTour(
        int rows,
        int cols,
        int currentRow,
        int currentCol,
        int[][] chessboard,
        int moveCount
    ) {
        // Base case: if all cells have been visited, we've found a solution
        if (moveCount == rows * cols) {
            return true;
        }

        // Try all possible knight moves
        for (int newRow = 0; newRow < rows; newRow++) {
            for (int newCol = 0; newCol < cols; newCol++) {
                // Check if the move is valid
                if (
                    !isValidMove(
                        chessboard,
                        currentRow,
                        currentCol,
                        newRow,
                        newCol
                    )
                ) {
                    continue;
                }

                chessboard[newRow][newCol] = moveCount;

                // Recursively try to solve from this new position
                if (
                    solveKnightsTour(
                        rows,
                        cols,
                        newRow,
                        newCol,
                        chessboard,
                        moveCount + 1
                    )
                ) {
                    return true;
                }

                // If the move doesn't lead to a solution, backtrack
                chessboard[newRow][newCol] = 0;
            }
        }

        // If no solution is found from the current position
        return false;
    }

    private boolean isValidMove(
        int[][] chessboard,
        int fromRow,
        int fromCol,
        int toRow,
        int toCol
    ) {
        return (
            toRow >= 0 &&
            toCol >= 0 &&
            toRow < chessboard.length &&
            toCol < chessboard[0].length &&
            Math.min(Math.abs(fromRow - toRow), Math.abs(fromCol - toCol)) ==
            1 &&
            Math.max(Math.abs(fromRow - toRow), Math.abs(fromCol - toCol)) ==
            2 &&
            chessboard[toRow][toCol] == 0
        );
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2664_TheKnightSTour_Approach2.java`](./Solution2664_TheKnightSTour_Approach2.java)

```java
import java.util.*;

public class Solution2664_TheKnightSTour_Approach2 {

    // Possible knight moves: (row, column) pairs
    int[][] knightMoves = {
        { -1, -2 },
        { -2, -1 },
        { -1, 2 },
        { -2, 1 },
        { 1, -2 },
        { 2, -1 },
        { 1, 2 },
        { 2, 1 },
    };

    public int[][] tourOfKnight(int m, int n, int r, int c) {
        int[][] chessboard = new int[m][n];
        chessboard[r][c] = -1;

        solveKnightsTour(m, n, r, c, chessboard, 1);

        // Reset starting position to 0
        chessboard[r][c] = 0;
        return chessboard;
    }

    private boolean solveKnightsTour(
        int rows,
        int cols,
        int currentRow,
        int currentCol,
        int[][] chessboard,
        int moveCount
    ) {
        // Base case: if all cells are visited, we've found a solution
        if (moveCount == rows * cols) return true;

        // Get and sort possible next moves based on Warnsdorff's rule
        List<int[]> nextMoves = getNextMovesWarnsdorff(
            chessboard,
            currentRow,
            currentCol
        );

        // Try each possible move
        for (int[] move : nextMoves) {
            int nextRow = currentRow + knightMoves[move[1]][0];
            int nextCol = currentCol + knightMoves[move[1]][1];

            if (!isValidMove(chessboard, nextRow, nextCol)) continue;

            chessboard[nextRow][nextCol] = moveCount;

            // Recursively try to solve from this new position
            if (
                solveKnightsTour(
                    rows,
                    cols,
                    nextRow,
                    nextCol,
                    chessboard,
                    moveCount + 1
                )
            ) {
                return true;
            }

            // If the move doesn't lead to a solution, backtrack
            chessboard[nextRow][nextCol] = 0;
        }

        return false; // No solution found from this position
    }

    // Implement Warnsdorff's rule: prefer moves with fewer onward moves
    private List<int[]> getNextMovesWarnsdorff(
        int[][] chessboard,
        int row,
        int col
    ) {
        List<int[]> nextMoves = new ArrayList<>();
        for (int moveIndex = 0; moveIndex < 8; moveIndex++) {
            int nextRow = row + knightMoves[moveIndex][0];
            int nextCol = col + knightMoves[moveIndex][1];
            int accessibilityScore = countAccessibleMoves(
                chessboard,
                nextRow,
                nextCol
            );
            nextMoves.add(new int[] { accessibilityScore, moveIndex });
        }
        // Sort moves based on accessibility (fewer accessible squares first)
        Collections.sort(nextMoves, (a, b) -> a[0] - b[0]);
        return nextMoves;
    }

    private int countAccessibleMoves(int[][] chessboard, int row, int col) {
        int count = 0;
        for (int[] move : knightMoves) {
            int nextRow = row + move[0];
            int nextCol = col + move[1];
            if (isValidMove(chessboard, nextRow, nextCol)) count++;
        }
        return count;
    }

    private boolean isValidMove(int[][] chessboard, int row, int col) {
        return (
            row >= 0 &&
            col >= 0 &&
            row < chessboard.length &&
            col < chessboard[0].length &&
            chessboard[row][col] == 0
        );
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2664_TheKnightSTour_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2664_the_knight_s_tour/java/Solution2664_TheKnightSTour_Approach1Test.java)
- [`Solution2664_TheKnightSTour_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_2664_the_knight_s_tour/java/Solution2664_TheKnightSTour_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
