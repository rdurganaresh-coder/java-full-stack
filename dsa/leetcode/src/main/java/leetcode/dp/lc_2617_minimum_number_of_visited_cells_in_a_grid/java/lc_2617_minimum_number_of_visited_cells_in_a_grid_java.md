<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2617 — Minimum Number of Visited Cells in a Grid

### *Dynamic Programming · Array, Dynamic Programming, Stack, Breadth-First Search, Union-Find, Heap (Priority Queue), Matrix, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2617** | 🔴 Hard | Array, Dynamic Programming, Stack, Breadth-First Search, Union-Find, Heap (Priority Queue), Matrix, Monotonic Stack | [`Solution2617_MinimumNumberOfVisitedCellsInAGrid.java`](./Solution2617_MinimumNumberOfVisitedCellsInAGrid.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-visited-cells-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `m x n` integer matrix `grid`. Your initial position is at the **top-left** cell `(0, 0)`.

Starting from the cell `(i, j)`, you can move to one of the following cells:

  * Cells `(i, k)` with `j < k <= grid[i][j] + j` (rightward movement), or
  * Cells `(k, j)` with `i < k <= grid[i][j] + i` (downward movement).



Return _the minimum number of cells you need to visit to reach the**bottom-right** cell_ `(m - 1, n - 1)`. If there is no valid path, return `-1`.

**Example 1:**

![](./images/lc_2617_minimum_number_of_visited_cells_in_a_grid_img1.png)
    
    
    **Input:** grid = [[3,4,2,1],[4,2,3,1],[2,1,0,0],[2,4,0,0]]
    **Output:** 4
    **Explanation:** The image above shows one of the paths that visits exactly 4 cells.
    

**Example 2:**

![](./images/lc_2617_minimum_number_of_visited_cells_in_a_grid_img2.png)
    
    
    **Input:** grid = [[3,4,2,1],[4,2,1,1],[2,1,1,0],[3,4,1,0]]
    **Output:** 3
    **Explanation:** The image above shows one of the paths that visits exactly 3 cells.
    

**Example 3:**

![](./images/lc_2617_minimum_number_of_visited_cells_in_a_grid_img3.png)
    
    
    **Input:** grid = [[2,1,0],[1,0,0]]
    **Output:** -1
    **Explanation:** It can be proven that no path exists.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `0 <= grid[i][j] < m * n`
  * `grid[m - 1][n - 1] == 0`

---

## ☕ Java Solutions

### 💡 Approach 1: beginner friendly — [`Solution2617_MinimumNumberOfVisitedCellsInAGrid.java`](./Solution2617_MinimumNumberOfVisitedCellsInAGrid.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
You are given a 2D grid where from each cell (i, j) you can jump right or down by at most grid[i][j] steps. The goal is to reach the bottom-right corner using the minimum number of visited cells.

A naive solution checks all possible jumps at each cell, which leads to TLE due to repeated scanning.
To optimize, we notice:

You only care about reaching the goal in the fewest jumps.

So you can use Dynamic Programming, where dp[i][j] stores the minimum number of steps needed to reach the goal from cell (i, j).

To avoid scanning all possible jumps, we use monotonic deques to always track the best reachable cell in a row or column.

**Approach**

<!-- Describe your approach to solving the problem. -->
DP Table Setup:

Let dp[i][j] be the minimum number of steps to reach the bottom-right corner from (i, j).

Initialize dp[m-1][n-1] = 1 (goal cell), others to ∞.

Monotonic Deques:

For each row i, keep a deque rowDeque[i] storing columns j sorted by increasing dp[i][j] values.

For each column j, keep a deque colDeque[j] storing rows i sorted similarly.

Traversal:

Traverse the grid from bottom-right to top-left.

For each cell (i, j):

Use rowDeque[i] to find the best cell to jump to on the right.

Use colDeque[j] to find the best cell to jump to downward.

If either is reachable, update dp[i][j] = 1 + min(dp[i][bestRight], dp[bestDown]).

Deque Maintenance:

For each deque, remove values out of jump range.

Also remove values from the front that are worse (larger dp) than the current one to keep the deque optimal.

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
Each cell (i, j) is:

Visited once.

Inserted and removed from its rowDeque and colDeque at most once.

So total time is:
O(m × n)

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
dp table: O(m × n)

rowDeque array: O(m × n) in worst case (each cell in its row's deque)

colDeque array: O(m × n) in worst case

So overall:
O(m × n) space

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-visited-cells-in-a-grid/solutions/6923327/)_

```java
import java.util.*;

public class Solution2617_MinimumNumberOfVisitedCellsInAGrid {
    public int minimumVisitedCells(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        // distance to each cell; -1 = not reached yet
        int[][] dist = new int[m][n];
        for (int[] row : dist) Arrays.fill(row, -1);

        // For each row i, rowSets[i] contains all js in [0..n-1] not yet visited in that row
        TreeSet<Integer>[] rowSets = new TreeSet[m];
        for (int i = 0; i < m; i++) {
            rowSets[i] = new TreeSet<>();
            for (int j = 0; j < n; j++) rowSets[i].add(j);
        }
        // For each col j, colSets[j] contains all is in [0..m-1] not yet visited in that col
        TreeSet<Integer>[] colSets = new TreeSet[n];
        for (int j = 0; j < n; j++) {
            colSets[j] = new TreeSet<>();
            for (int i = 0; i < m; i++) colSets[j].add(i);
        }

        Deque<int[]> q = new ArrayDeque<>();
        dist[0][0] = 1;
        q.addLast(new int[]{0, 0});
        rowSets[0].remove(0);
        colSets[0].remove(0);

        while (!q.isEmpty()) {
            int[] cur = q.removeFirst();
            int x = cur[0], y = cur[1], d = dist[x][y];
            int jump = grid[x][y];

            // 1) Sweep right in row x: all j in (y, y+jump]
            Integer j = rowSets[x].higher(y);
            while (j != null && j <= y + jump) {
                dist[x][j] = d + 1;
                q.addLast(new int[]{x, j});
                rowSets[x].remove(j);
                colSets[j].remove(x);
                j = rowSets[x].higher(j);
            }

            // 2) Sweep down in col y: all i in (x, x+jump]
            Integer i = colSets[y].higher(x);
            while (i != null && i <= x + jump) {
                dist[i][y] = d + 1;
                q.addLast(new int[]{i, y});
                colSets[y].remove(i);
                rowSets[i].remove(y);
                i = colSets[y].higher(i);
            }
        }

        return dist[m - 1][n - 1];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2617_MinimumNumberOfVisitedCellsInAGridTest.java`](../../../../../../test/java/leetcode/dp/lc_2617_minimum_number_of_visited_cells_in_a_grid/java/Solution2617_MinimumNumberOfVisitedCellsInAGridTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
