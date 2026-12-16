<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1368 — Minimum Cost to Make at Least One Valid Path in a Grid

### *Graphs & Shortest Path · Array, Breadth-First Search, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path, 0-1 BFS, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1368** | 🔴 Hard | Array, Breadth-First Search, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path, 0-1 BFS, Dijkstra's Algorithm | [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1.java`](./Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1.java) · [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2.java`](./Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2.java) · [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3.java`](./Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` grid. Each cell of the grid has a sign pointing to the next cell you should visit if you are currently in this cell. The sign of `grid[i][j]` can be:

  * `1` which means go to the cell to the right. (i.e go from `grid[i][j]` to `grid[i][j + 1]`)
  * `2` which means go to the cell to the left. (i.e go from `grid[i][j]` to `grid[i][j - 1]`)
  * `3` which means go to the lower cell. (i.e go from `grid[i][j]` to `grid[i + 1][j]`)
  * `4` which means go to the upper cell. (i.e go from `grid[i][j]` to `grid[i - 1][j]`)



Notice that there could be some signs on the cells of the grid that point outside the grid.

You will initially start at the upper left cell `(0, 0)`. A valid path in the grid is a path that starts from the upper left cell `(0, 0)` and ends at the bottom-right cell `(m - 1, n - 1)` following the signs on the grid. The valid path does not have to be the shortest.

You can modify the sign on a cell with `cost = 1`. You can modify the sign on a cell **one time only**.

Return _the minimum cost to make the grid have at least one valid path_.

**Example 1:**

![](./images/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid_img1.png)
    
    
    **Input:** grid = [[1,1,1,1],[2,2,2,2],[1,1,1,1],[2,2,2,2]]
    **Output:** 3
    **Explanation:** You will start at point (0, 0).
    The path to (3, 3) is as follows. (0, 0) --> (0, 1) --> (0, 2) --> (0, 3) change the arrow to down with cost = 1 --> (1, 3) --> (1, 2) --> (1, 1) --> (1, 0) change the arrow to down with cost = 1 --> (2, 0) --> (2, 1) --> (2, 2) --> (2, 3) change the arrow to down with cost = 1 --> (3, 3)
    The total cost = 3.
    

**Example 2:**

![](./images/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid_img2.png)
    
    
    **Input:** grid = [[1,1,3],[3,2,2],[1,1,4]]
    **Output:** 0
    **Explanation:** You can follow the path from (0, 0) to (2, 2).
    

**Example 3:**

![](./images/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid_img3.png)
    
    
    **Input:** grid = [[1,2],[4,3]]
    **Output:** 1
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 100`
  * `1 <= grid[i][j] <= 4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1.java`](./Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires finding the minimum cost to reach the bottom-right cell of a grid, where each cell has a direction and changing the direction incurs a cost. This suggests using a graph traversal algorithm with a priority queue to explore the least costly paths first.

**Approach**

<!-- Describe your approach to solving the problem. -->
1. Use a 0-1 BFS (Breadth-First Search) algorithm with a deque (double-ended queue).
2. Initialize a 2D array minCost to store the minimum cost to reach each cell.
3. Start from the top-left cell (0,0) and explore neighboring cells.
4. If the current direction matches the grid's direction, add the cell to the front of the deque (no cost).
5. If the direction doesn't match, add the cell to the back of the deque (cost of 1).
6. Continue until the bottom-right cell is reached or all cells are explored.

**Complexity**

- Time complexity: O(m*n)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m*n)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/solutions/6296482/)_

```java
import java.util.*;

public class Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1 {

    public int minCost(int[][] grid) {
        int numRows = grid.length, numCols = grid[0].length;
        int[][] minChanges = new int[numRows][numCols];

        // Initialize all cells with max value
        for (int[] row : minChanges) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        minChanges[0][0] = 0;

        while (true) {
            // Store previous state to check for convergence
            int[][] prevState = new int[numRows][numCols];
            for (int row = 0; row < numRows; row++) {
                prevState[row] = Arrays.copyOf(minChanges[row], numCols);
            }

            // Forward pass: check cells coming from left and top
            for (int row = 0; row < numRows; row++) {
                for (int col = 0; col < numCols; col++) {
                    // Check cell above
                    if (row > 0) {
                        minChanges[row][col] = Math.min(
                            minChanges[row][col],
                            minChanges[row - 1][col] +
                            (grid[row - 1][col] == 3 ? 0 : 1)
                        );
                    }
                    // Check cell to the left
                    if (col > 0) {
                        minChanges[row][col] = Math.min(
                            minChanges[row][col],
                            minChanges[row][col - 1] +
                            (grid[row][col - 1] == 1 ? 0 : 1)
                        );
                    }
                }
            }

            // Backward pass: check cells coming from right and bottom
            for (int row = numRows - 1; row >= 0; row--) {
                for (int col = numCols - 1; col >= 0; col--) {
                    // Check cell below
                    if (row < numRows - 1) {
                        minChanges[row][col] = Math.min(
                            minChanges[row][col],
                            minChanges[row + 1][col] +
                            (grid[row + 1][col] == 4 ? 0 : 1)
                        );
                    }
                    // Check cell to the right
                    if (col < numCols - 1) {
                        minChanges[row][col] = Math.min(
                            minChanges[row][col],
                            minChanges[row][col + 1] +
                            (grid[row][col + 1] == 2 ? 0 : 1)
                        );
                    }
                }
            }

            // If no changes were made in this iteration, we've found optimal solution
            if (Arrays.deepEquals(prevState, minChanges)) {
                break;
            }
        }

        return minChanges[numRows - 1][numCols - 1];
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2.java`](./Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2.java)

```java
import java.util.*;

public class Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2 {

    // Direction vectors: right, left, down, up (matching grid values 1,2,3,4)
    int[][] dirs = new int[][] { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

    public int minCost(int[][] grid) {
        int numRows = grid.length, numCols = grid[0].length;

        // Min-heap ordered by cost. Each element is [cost, row, col]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.offer(new int[] { 0, 0, 0 });

        // Track minimum cost to reach each cell
        int[][] minCost = new int[numRows][numCols];
        for (int row = 0; row < numRows; row++) {
            Arrays.fill(minCost[row], Integer.MAX_VALUE);
        }
        minCost[0][0] = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int cost = curr[0], row = curr[1], col = curr[2];

            // Skip if we've found a better path to this cell
            if (minCost[row][col] != cost) continue;

            // Try all four directions
            for (int dir = 0; dir < 4; dir++) {
                int newRow = row + dirs[dir][0];
                int newCol = col + dirs[dir][1];

                // Check if new position is valid
                if (
                    newRow >= 0 &&
                    newRow < numRows &&
                    newCol >= 0 &&
                    newCol < numCols
                ) {
                    // Add cost=1 if we need to change direction
                    int newCost = cost + (dir != (grid[row][col] - 1) ? 1 : 0);

                    // Update if we found a better path
                    if (minCost[newRow][newCol] > newCost) {
                        minCost[newRow][newCol] = newCost;
                        pq.offer(new int[] { newCost, newRow, newCol });
                    }
                }
            }
        }

        return minCost[numRows - 1][numCols - 1];
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3.java`](./Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3.java)

```java
import java.util.*;

public class Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3 {

    // Direction vectors: right, left, down, up (matching grid values 1,2,3,4)
    private final int[][] dirs = { { 0, 1 }, { 0, -1 }, { 1, 0 }, { -1, 0 } };

    public int minCost(int[][] grid) {
        int numRows = grid.length, numCols = grid[0].length;

        // Track minimum cost to reach each cell
        int[][] minCost = new int[numRows][numCols];
        for (int[] row : minCost) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        // Use deque for 0-1 BFS - add zero cost moves to front, cost=1 to back
        Deque<int[]> deque = new ArrayDeque<>();
        deque.offerFirst(new int[] { 0, 0 });
        minCost[0][0] = 0;

        while (!deque.isEmpty()) {
            int[] curr = deque.pollFirst();
            int row = curr[0], col = curr[1];

            // Try all four directions
            for (int dir = 0; dir < 4; dir++) {
                int newRow = row + dirs[dir][0];
                int newCol = col + dirs[dir][1];
                int cost = (grid[row][col] != (dir + 1)) ? 1 : 0;

                // If position is valid and we found a better path
                if (
                    isValid(newRow, newCol, numRows, numCols) &&
                    minCost[row][col] + cost < minCost[newRow][newCol]
                ) {
                    minCost[newRow][newCol] = minCost[row][col] + cost;

                    // Add to back if cost=1, front if cost=0
                    if (cost == 1) {
                        deque.offerLast(new int[] { newRow, newCol });
                    } else {
                        deque.offerFirst(new int[] { newRow, newCol });
                    }
                }
            }
        }

        return minCost[numRows - 1][numCols - 1];
    }

    // Check if coordinates are within grid bounds
    private boolean isValid(int row, int col, int numRows, int numCols) {
        return row >= 0 && row < numRows && col >= 0 && col < numCols;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid/java/Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach1Test.java)
- [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid/java/Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach2Test.java)
- [`Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_1368_minimum_cost_to_make_at_least_one_valid_path_in_a_grid/java/Solution1368_MinimumCostToMakeAtLeastOneValidPathInAGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
