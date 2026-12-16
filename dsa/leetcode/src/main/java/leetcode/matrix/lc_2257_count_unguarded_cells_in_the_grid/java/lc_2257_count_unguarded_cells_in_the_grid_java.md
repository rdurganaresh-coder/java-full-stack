<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2257 — Count Unguarded Cells in the Grid

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2257** | 🟡 Medium | Array, Matrix, Simulation | [`Solution2257_CountUnguardedCellsInTheGrid_Approach1.java`](./Solution2257_CountUnguardedCellsInTheGrid_Approach1.java) · [`Solution2257_CountUnguardedCellsInTheGrid_Approach2.java`](./Solution2257_CountUnguardedCellsInTheGrid_Approach2.java) · [`Solution2257_CountUnguardedCellsInTheGrid_Approach3.java`](./Solution2257_CountUnguardedCellsInTheGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-unguarded-cells-in-the-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given two integers `m` and `n` representing a **0-indexed** `m x n` grid. You are also given two 2D integer arrays `guards` and `walls` where `guards[i] = [row_i, col_i]` and `walls[j] = [row_j, col_j]` represent the positions of the `i^th` guard and `j^th` wall respectively.

A guard can see **every** cell in the four cardinal directions (north, east, south, or west) starting from their position unless **obstructed** by a wall or another guard. A cell is **guarded** if there is **at least** one guard that can see it.

Return _the number of unoccupied cells that are**not** **guarded**._

**Example 1:**

![](./images/lc_2257_count_unguarded_cells_in_the_grid_img1.png)
    
    
    **Input:** m = 4, n = 6, guards = [[0,0],[1,1],[2,3]], walls = [[0,1],[2,2],[1,4]]
    **Output:** 7
    **Explanation:** The guarded and unguarded cells are shown in red and green respectively in the above diagram.
    There are a total of 7 unguarded cells, so we return 7.
    

**Example 2:**

![](./images/lc_2257_count_unguarded_cells_in_the_grid_img2.png)
    
    
    **Input:** m = 3, n = 3, guards = [[1,1]], walls = [[0,1],[1,0],[2,1],[1,2]]
    **Output:** 4
    **Explanation:** The unguarded cells are shown in green in the above diagram.
    There are a total of 4 unguarded cells, so we return 4.
    

**Constraints:**

  * `1 <= m, n <= 10^5`
  * `2 <= m * n <= 10^5`
  * `1 <= guards.length, walls.length <= 5 * 10^4`
  * `2 <= guards.length + walls.length <= m * n`
  * `guards[i].length == walls[j].length == 2`
  * `0 <= row_i, row_j < m`
  * `0 <= col_i, col_j < n`
  * All the positions in `guards` and `walls` are **unique**.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2257_CountUnguardedCellsInTheGrid_Approach1.java`](./Solution2257_CountUnguardedCellsInTheGrid_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**1 (all beats 95-100%)**

- Complexy: Time O(m * n) & Space O(m * n)

**2 DFS - Depth-First Search (from video)**

- Complexy: Time O(m * n) & Space O(m * n)

**3 Overkill (C++: [0ms CPU:100% RAM:100%](https://leetcode.com/problems/count-unguarded-cells-in-the-grid/submissions/1458805101) , Java: [v1 18ms](https://leetcode.com/problems/count-unguarded-cells-in-the-grid/submissions/1459189717) , [v2 18ms](https://leetcode.com/problems/count-unguarded-cells-in-the-grid/submissions/1459208503) )**

- Bit manipulation,CPU instruction, I/O, Static array, Compiler Optymalization, bit shifting

**Explanation #1 Aapproach**

---

**Execution**

1.  Create empty grid
2.  Mark walls and guards
3. Guard Vision Checking
    - For each guard, mark cells they can see in all 4 directions
    1. Start from guard position
    2. Move in one direction until hitting boundary/wall/guard
    3. Mark all cells along the way as guarded

4.  Count remaining unguarded cells

- 0 = empty/unguarded cell
- 1 = guarded cell
- 2 = wall or guard

**Easier to understand version, same approach**

Done.

---

_Explanation source: [original post](https://leetcode.com/problems/count-unguarded-cells-in-the-grid/solutions/6067031/)_

```java
import java.util.*;

public class Solution2257_CountUnguardedCellsInTheGrid_Approach1 {

    private static final int UNGUARDED = 0;
    private static final int GUARDED = 1;
    private static final int GUARD = 2;
    private static final int WALL = 3;

    public void markguarded(int row, int col, int[][] grid) {
        // Traverse upwards
        for (int r = row - 1; r >= 0; r--) {
            if (grid[r][col] == WALL || grid[r][col] == GUARD) break;
            grid[r][col] = GUARDED;
        }
        // Traverse downwards
        for (int r = row + 1; r < grid.length; r++) {
            if (grid[r][col] == WALL || grid[r][col] == GUARD) break;
            grid[r][col] = GUARDED;
        }
        // Traverse leftwards
        for (int c = col - 1; c >= 0; c--) {
            if (grid[row][c] == WALL || grid[row][c] == GUARD) break;
            grid[row][c] = GUARDED;
        }
        // Traverse rightwards
        for (int c = col + 1; c < grid[0].length; c++) {
            if (grid[row][c] == WALL || grid[row][c] == GUARD) break;
            grid[row][c] = GUARDED;
        }
    }

    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        int[][] grid = new int[m][n];

        // Mark guards' positions
        for (int[] guard : guards) {
            grid[guard[0]][guard[1]] = GUARD;
        }

        // Mark walls' positions
        for (int[] wall : walls) {
            grid[wall[0]][wall[1]] = WALL;
        }

        // Mark cells as guarded by traversing from each guard
        for (int[] guard : guards) {
            markguarded(guard[0], guard[1], grid);
        }

        // Count unguarded cells
        int count = 0;
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == UNGUARDED) count++;
            }
        }
        return count;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2257_CountUnguardedCellsInTheGrid_Approach2.java`](./Solution2257_CountUnguardedCellsInTheGrid_Approach2.java)

```java
import java.util.*;

public class Solution2257_CountUnguardedCellsInTheGrid_Approach2 {

    private static final int UNGUARDED = 0;
    private static final int GUARDED = 1;
    private static final int GUARD = 2;
    private static final int WALL = 3;

    // Depth-First Search to mark guarded cells
    private void recurse(int row, int col, int[][] grid, char direction) {
        if (
            row < 0 ||
            row >= grid.length ||
            col < 0 ||
            col >= grid[0].length ||
            grid[row][col] == GUARD ||
            grid[row][col] == WALL
        ) {
            return;
        }
        grid[row][col] = GUARDED; // Mark cell as guarded
        if (direction == 'U') recurse(row - 1, col, grid, 'U'); // Up
        if (direction == 'D') recurse(row + 1, col, grid, 'D'); // Down
        if (direction == 'L') recurse(row, col - 1, grid, 'L'); // Left
        if (direction == 'R') recurse(row, col + 1, grid, 'R'); // Right
    }

    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        int[][] grid = new int[m][n];

        // Mark guards' positions
        for (int[] guard : guards) {
            grid[guard[0]][guard[1]] = GUARD;
        }

        // Mark walls' positions
        for (int[] wall : walls) {
            grid[wall[0]][wall[1]] = WALL;
        }

        // Mark cells as guarded by traversing from each guard
        for (int[] guard : guards) {
            recurse(guard[0] - 1, guard[1], grid, 'U'); // Up
            recurse(guard[0] + 1, guard[1], grid, 'D'); // Down
            recurse(guard[0], guard[1] - 1, grid, 'L'); // Left
            recurse(guard[0], guard[1] + 1, grid, 'R'); // Right
        }

        // Count unguarded cells
        int count = 0;
        for (int[] row : grid) {
            for (int cell : row) {
                if (cell == UNGUARDED) count++;
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2257_CountUnguardedCellsInTheGrid_Approach3.java`](./Solution2257_CountUnguardedCellsInTheGrid_Approach3.java)

```java
import java.util.*;

public class Solution2257_CountUnguardedCellsInTheGrid_Approach3 {

    private static final int UNGUARDED = 0;
    private static final int GUARDED = 1;
    private static final int GUARD = 2;
    private static final int WALL = 3;

    public int countUnguarded(int m, int n, int[][] guards, int[][] walls) {
        // Create and initialize grid
        int[][] grid = new int[m][n];

        // Mark guards' positions
        for (int[] guard : guards) {
            grid[guard[0]][guard[1]] = GUARD;
        }

        // Mark walls' positions
        for (int[] wall : walls) {
            grid[wall[0]][wall[1]] = WALL;
        }

        // Horizontal passes
        for (int row = 0; row < m; row++) {
            // Left to right pass
            boolean isGuardLineActive = grid[row][0] == GUARD;
            for (int col = 1; col < n; col++) {
                isGuardLineActive = updateCellVisibility(
                    grid,
                    row,
                    col,
                    isGuardLineActive
                );
            }

            // Right to left pass
            isGuardLineActive = grid[row][n - 1] == GUARD;
            for (int col = n - 2; col >= 0; col--) {
                isGuardLineActive = updateCellVisibility(
                    grid,
                    row,
                    col,
                    isGuardLineActive
                );
            }
        }

        // Vertical passes
        for (int col = 0; col < n; col++) {
            // Top to bottom pass
            boolean isGuardLineActive = grid[0][col] == GUARD;
            for (int row = 1; row < m; row++) {
                isGuardLineActive = updateCellVisibility(
                    grid,
                    row,
                    col,
                    isGuardLineActive
                );
            }

            // Bottom to top pass
            isGuardLineActive = grid[m - 1][col] == GUARD;
            for (int row = m - 2; row >= 0; row--) {
                isGuardLineActive = updateCellVisibility(
                    grid,
                    row,
                    col,
                    isGuardLineActive
                );
            }
        }

        // Count unguarded cells
        int count = 0;
        for (int row = 0; row < m; row++) {
            for (int col = 0; col < n; col++) {
                if (grid[row][col] == UNGUARDED) {
                    count++;
                }
            }
        }

        return count;
    }

    // Helper method to update cell visibility
    private boolean updateCellVisibility(
        int[][] grid,
        int row,
        int col,
        boolean isGuardLineActive
    ) {
        // If current cell is a guard, reactivate the guard line
        if (grid[row][col] == GUARD) {
            return true;
        }

        // If current cell is a wall, deactivate the guard line
        if (grid[row][col] == WALL) {
            return false;
        }

        // If guard line is active, mark cell as guarded
        if (isGuardLineActive) {
            grid[row][col] = GUARDED;
        }

        return isGuardLineActive;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2257_CountUnguardedCellsInTheGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2257_count_unguarded_cells_in_the_grid/java/Solution2257_CountUnguardedCellsInTheGrid_Approach1Test.java)
- [`Solution2257_CountUnguardedCellsInTheGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2257_count_unguarded_cells_in_the_grid/java/Solution2257_CountUnguardedCellsInTheGrid_Approach2Test.java)
- [`Solution2257_CountUnguardedCellsInTheGrid_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2257_count_unguarded_cells_in_the_grid/java/Solution2257_CountUnguardedCellsInTheGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
