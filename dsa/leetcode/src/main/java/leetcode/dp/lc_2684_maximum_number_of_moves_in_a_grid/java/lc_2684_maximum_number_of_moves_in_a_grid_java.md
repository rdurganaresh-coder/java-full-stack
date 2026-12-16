<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2684 — Maximum Number of Moves in a Grid

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2684** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution2684_MaximumNumberOfMovesInAGrid_Approach1.java`](./Solution2684_MaximumNumberOfMovesInAGrid_Approach1.java) · [`Solution2684_MaximumNumberOfMovesInAGrid_Approach2.java`](./Solution2684_MaximumNumberOfMovesInAGrid_Approach2.java) · [`Solution2684_MaximumNumberOfMovesInAGrid_Approach3.java`](./Solution2684_MaximumNumberOfMovesInAGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-moves-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `m x n` matrix `grid` consisting of **positive** integers.

You can start at **any** cell in the first column of the matrix, and traverse the grid in the following way:

  * From a cell `(row, col)`, you can move to any of the cells: `(row - 1, col + 1)`, `(row, col + 1)` and `(row + 1, col + 1)` such that the value of the cell you move to, should be **strictly** bigger than the value of the current cell.



Return _the**maximum** number of **moves** that you can perform._

**Example 1:**

![](./images/lc_2684_maximum_number_of_moves_in_a_grid_img1.png)
    
    
    **Input:** grid = [[2,4,3,5],[5,4,9,3],[3,4,2,11],[10,9,13,15]]
    **Output:** 3
    **Explanation:** We can start at the cell (0, 0) and make the following moves:
    - (0, 0) -> (0, 1).
    - (0, 1) -> (1, 2).
    - (1, 2) -> (2, 3).
    It can be shown that it is the maximum number of moves that can be made.

**Example 2:**
    
    
    ![](./images/lc_2684_maximum_number_of_moves_in_a_grid_img2.png)
    **Input:** grid = [[3,2,4],[2,1,9],[1,1,7]]
    **Output:** 0
    **Explanation:** Starting from any cell in the first column we cannot perform any moves.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `2 <= m, n <= 1000`
  * `4 <= m * n <= 10^5`
  * `1 <= grid[i][j] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2684_MaximumNumberOfMovesInAGrid_Approach1.java`](./Solution2684_MaximumNumberOfMovesInAGrid_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Without comments**

**Complexity**

- Time complexity: O(m * n)

- Space complexity: O(m)

**Most common Interview Matrix Problems**

From the most to the least common  (from GitHub/reddit):

[[54. Spiral Matrix]](https://leetcode.com/problems/spiral-matrix/description/) [[48. Rotate Image]](https://leetcode.com/problems/rotate-image/description/)  [[73. Set Matrix Zeroes]](https://leetcode.com/problems/set-matrix-zeroes/description/) [[240. Search a 2D Matrix II]](https://leetcode.com/problems/set-matrix-zeroes/description/)  [[329. Longest Increasing Path in a Matrix]](https://leetcode.com/problems/longest-increasing-path-in-a-matrix/description/) [[1252. Cells with Odd Values in a Matrix]](https://leetcode.com/problems/cells-with-odd-values-in-a-matrix/description/)

**Matrix BFS Template**

**Explanation**

---

**1. Understanding**

- We have a grid where we can start from any cell in the first column
- From each cell, we can move diagonally up-right, right, or diagonally down-right
- We can only move to cells with strictly larger values
- Goal: Find maximum possible moves

**2. Approach**

- Use dynamic programming to track reachable cells
- Process the grid column by column
- For each cell, check if we can reach it from previous column

**3. Algorithm**

- For each column j (starting from 1):
    - For each row i:
        - Check three possible moves: a. From top-left (i-1, j-1) b. From left (i, j-1) c. From bottom-left (i+1, j-1)
        - Update dp[i] with maximum possible moves

**4. Details**

- Use leftTop variable to track previous diagonal value
- Use found flag to check if current column is reachable
- Break if no cell in current column is reachable

**5. Optimalization**

- Only store one column of dp values at a time
- Early termination when no cells are reachable
- Efficient tracking of diagonal values

---

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-moves-in-a-grid/solutions/5980453/)_

```java
import java.util.*;

public class Solution2684_MaximumNumberOfMovesInAGrid_Approach1 {

    // The three possible directions for the next column.
    private final int[] dirs = { -1, 0, 1 };

    public int maxMoves(int[][] grid) {
        int M = grid.length, N = grid[0].length;

        Queue<int[]> q = new LinkedList<>();
        boolean[][] vis = new boolean[M][N];

        // Enqueue the cells in the first column.
        for (int i = 0; i < M; i++) {
            vis[i][0] = true;
            q.offer(new int[] { i, 0, 0 });
        }

        int maxMoves = 0;
        while (!q.isEmpty()) {
            int sz = q.size();

            while (sz-- > 0) {
                int[] v = q.poll();

                // Current cell with the number of moves made so far.
                int row = v[0], col = v[1], count = v[2];

                maxMoves = Math.max(maxMoves, count);

                for (int dir : dirs) {
                    // Next cell after the move.
                    int newRow = row + dir, newCol = col + 1;

                    // If the next cell isn't visited yet and is greater than
                    // the current cell value, add it to the queue with the
                    // incremented move count.
                    if (
                        newRow >= 0 &&
                        newCol >= 0 &&
                        newRow < M &&
                        newCol < N &&
                        !vis[newRow][newCol] &&
                        grid[row][col] < grid[newRow][newCol]
                    ) {
                        vis[newRow][newCol] = true;
                        q.offer(new int[] { newRow, newCol, count + 1 });
                    }
                }
            }
        }

        return maxMoves;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2684_MaximumNumberOfMovesInAGrid_Approach2.java`](./Solution2684_MaximumNumberOfMovesInAGrid_Approach2.java)

```java
import java.util.*;

public class Solution2684_MaximumNumberOfMovesInAGrid_Approach2 {

    // The three possible directions for the next column.
    private final int[] dirs = { -1, 0, 1 };

    private int DFS(int row, int col, int[][] grid, int[][] dp) {
        int M = grid.length, N = grid[0].length;

        // If we have calculated the moves required for this cell, return the answer and skip the recursion.
        if (dp[row][col] != -1) {
            return dp[row][col];
        }

        int maxMoves = 0;
        for (int dir : dirs) {
            // Next cell after the move.
            int newRow = row + dir, newCol = col + 1;

            // If the next cell is valid and greater than the current cell value,
            // perform recursion to that cell with updated value of moves.
            if (
                newRow >= 0 &&
                newCol >= 0 &&
                newRow < M &&
                newCol < N &&
                grid[row][col] < grid[newRow][newCol]
            ) {
                maxMoves = Math.max(
                    maxMoves,
                    1 + DFS(newRow, newCol, grid, dp)
                );
            }
        }

        dp[row][col] = maxMoves;
        return maxMoves;
    }

    public int maxMoves(int[][] grid) {
        int M = grid.length, N = grid[0].length;

        int[][] dp = new int[M][N];
        for (int i = 0; i < M; i++) {
            Arrays.fill(dp[i], -1);
        }

        int maxMoves = 0;
        // Start DFS from each cell in the first column.
        for (int i = 0; i < M; i++) {
            int movesRequired = DFS(i, 0, grid, dp);
            maxMoves = Math.max(maxMoves, movesRequired);
        }

        return maxMoves;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2684_MaximumNumberOfMovesInAGrid_Approach3.java`](./Solution2684_MaximumNumberOfMovesInAGrid_Approach3.java)

```java
import java.util.*;

public class Solution2684_MaximumNumberOfMovesInAGrid_Approach3 {

    public int maxMoves(int[][] grid) {
        int M = grid.length, N = grid[0].length;

        int[][] dp = new int[M][N];
        // Cells in the first column will have the moves as 1.
        // This is required to ensure we have a way if the cell is reachable or not
        // from the first column.
        for (int i = 0; i < M; i++) {
            dp[i][0] = 1;
        }

        int maxMoves = 0;
        for (int j = 1; j < N; j++) {
            for (int i = 0; i < M; i++) {
                // Check all the three next possible cells
                // Check if the next cell is greater than the previous one
                // Check if the previous cell was reachable,
                // if the value is > 0
                if (grid[i][j] > grid[i][j - 1] && dp[i][j - 1] > 0) {
                    dp[i][j] = Math.max(dp[i][j], dp[i][j - 1] + 1);
                }
                if (
                    i - 1 >= 0 &&
                    grid[i][j] > grid[i - 1][j - 1] &&
                    dp[i - 1][j - 1] > 0
                ) {
                    dp[i][j] = Math.max(dp[i][j], dp[i - 1][j - 1] + 1);
                }
                if (
                    i + 1 < M &&
                    grid[i][j] > grid[i + 1][j - 1] &&
                    dp[i + 1][j - 1] > 0
                ) {
                    dp[i][j] = Math.max(dp[i][j], dp[i + 1][j - 1] + 1);
                }

                maxMoves = Math.max(maxMoves, dp[i][j] - 1);
            }
        }

        return maxMoves;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2684_MaximumNumberOfMovesInAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2684_maximum_number_of_moves_in_a_grid/java/Solution2684_MaximumNumberOfMovesInAGrid_Approach1Test.java)
- [`Solution2684_MaximumNumberOfMovesInAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2684_maximum_number_of_moves_in_a_grid/java/Solution2684_MaximumNumberOfMovesInAGrid_Approach2Test.java)
- [`Solution2684_MaximumNumberOfMovesInAGrid_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2684_maximum_number_of_moves_in_a_grid/java/Solution2684_MaximumNumberOfMovesInAGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
