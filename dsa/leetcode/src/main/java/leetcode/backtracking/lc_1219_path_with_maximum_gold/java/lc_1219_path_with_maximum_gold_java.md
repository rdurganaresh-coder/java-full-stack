<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #1219 — Path with Maximum Gold

### *Backtracking · Array, Backtracking, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1219** | 🟡 Medium | Array, Backtracking, Matrix | [`Solution1219_PathWithMaximumGold_Approach1.java`](./Solution1219_PathWithMaximumGold_Approach1.java) · [`Solution1219_PathWithMaximumGold_Approach2.java`](./Solution1219_PathWithMaximumGold_Approach2.java) | [Open Problem](https://leetcode.com/problems/path-with-maximum-gold/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In a gold mine `grid` of size `m x n`, each cell in this mine has an integer representing the amount of gold in that cell, `0` if it is empty.

Return the maximum amount of gold you can collect under the conditions:

  * Every time you are located in a cell you will collect all the gold in that cell.
  * From your position, you can walk one step to the left, right, up, or down.
  * You can't visit the same cell more than once.
  * Never visit a cell with `0` gold.
  * You can start and stop collecting gold from **any** position in the grid that has some gold.



**Example 1:**
    
    
    **Input:** grid = [[0,6,0],[5,8,7],[0,9,0]]
    **Output:** 24
    **Explanation:**
    [[0,6,0],
     [5,8,7],
     [0,9,0]]
    Path to get the maximum gold, 9 -> 8 -> 7.
    

**Example 2:**
    
    
    **Input:** grid = [[1,0,7],[2,0,6],[3,4,5],[0,3,0],[9,0,20]]
    **Output:** 28
    **Explanation:**
    [[1,0,7],
     [2,0,6],
     [3,4,5],
     [0,3,0],
     [9,0,20]]
    Path to get the maximum gold, 1 -> 2 -> 3 -> 4 -> 5 -> 6 -> 7.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 15`
  * `0 <= grid[i][j] <= 100`
  * There are at most **25** cells containing gold.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1219_PathWithMaximumGold_Approach1.java`](./Solution1219_PathWithMaximumGold_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We perform a depth-first search from each cell containing gold, then explore all valid paths and backtrack to find the maximum gold that can be collected without revisiting cells.

**Approach**

Here\'s how the approach works:

1. We Iterate through the grid to find cells with gold.

2. For each cell with gold:

   a. We perform a depth-first search (DFS) starting from that cell.

   b. We mark the cell as visited to avoid revisiting before exploring it.

   c. Explore all four directions (up, down, left, right) from the current cell.

   d. In each direction, if the next cell is valid (within bounds, unvisited, and has gold), recursively call DFS from that cell.

   e. Keep track of the maximum gold collected in the current path.

   f. After exploring all paths, unmark the starting cell as visited to allow revisiting from other starting points.

3. Update the overall maximum gold collected if the current path\'s gold is greater.

4. Return the overall maximum gold collected from any starting cell.

---

**Some key points are**

- DFS to explore all paths from each starting cell.
- Marking cells as visited to avoid revisiting.
- Backtracking to explore all possible paths.
- Updating the maximum gold collected at each step.

**Complexity**

- Time complexity:`O(v * 3^v)`, where `v` is the number of non- zero cells

- Space complexity: `O(v * 3^v)`, where `v` is the number of non- zero cells

**Aproach : Optimized (Early Termination)**

- **Optimization**: The `checkIfAllNonZeros` function optimizes the solution by providing an early termination conditionwhen no cell is zero, leading to improved efficiency. Before starting the backtracking process, we check if its a grid containing only non zeroes. If it is, we return the sum of all non-zero values in the grid. Else backtracking function is called.

_Explanation source: [original post](https://leetcode.com/problems/path-with-maximum-gold/solutions/5154494/)_

```java
import java.util.*;

public class Solution1219_PathWithMaximumGold_Approach1 {
    private final int[] DIRECTIONS = new int[] { 0, 1, 0, -1, 0 };

    public int getMaximumGold(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int maxGold = 0;

        // Search for the path with the maximum gold starting from each cell
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                maxGold = Math.max(maxGold, dfsBacktrack(grid, rows, cols, row, col));
            }
        }
        return maxGold;
    }

    private int dfsBacktrack(int[][] grid, int rows, int cols, int row, int col) {
        // Base case: this cell is not in the matrix or this cell has no gold
        if (row < 0 || col < 0 || row == rows || col == cols || grid[row][col] == 0) {
            return 0;
        }
        int maxGold = 0;

        // Mark the cell as visited and save the value
        int originalVal = grid[row][col];
        grid[row][col] = 0;

        // Backtrack in each of the four directions
        for (int direction = 0; direction < 4; direction++) {
            maxGold = Math.max(maxGold,
                    dfsBacktrack(grid, rows, cols, DIRECTIONS[direction] + row,
                            DIRECTIONS[direction + 1] + col));
        }

        // Set the cell back to its original value
        grid[row][col] = originalVal;
        return maxGold + originalVal;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1219_PathWithMaximumGold_Approach2.java`](./Solution1219_PathWithMaximumGold_Approach2.java)

```java
import java.util.*;

public class Solution1219_PathWithMaximumGold_Approach2 {
    private final int[] DIRECTIONS = new int[] { 0, 1, 0, -1, 0 };
    public int getMaximumGold(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // Find the total amount of gold in the grid
        int totalGold = 0;
        for (int[] row : grid) {
            for (int cell : row) {
                totalGold += cell;
            }
        }

        // Search for the path with the maximum gold starting from each cell
        int maxGold = 0;
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] != 0) {
                    maxGold = Math.max(maxGold, bfsBacktrack(grid, rows, cols, row, col));
                    // If we found a path with the total gold, it's the max gold
                    if (maxGold == totalGold) {
                        return totalGold;
                    }
                }
            }
        }
        return maxGold;
    }

    // Helper function to perform BFS
    private int bfsBacktrack(int[][] grid, int rows, int cols, int row, int col) {
        Queue<Pair<int[], Set<String>>> queue = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        int maxGold = 0;
        visited.add(row + "," + col);
        queue.offer(new Pair<>(new int[] { row, col, grid[row][col] }, visited));

        while (!queue.isEmpty()) {
            Pair<int[], Set<String>> current = queue.poll();
            int currRow = current.getKey()[0];
            int currCol = current.getKey()[1];
            int currGold = current.getKey()[2];
            Set<String> currVis = current.getValue();
            maxGold = Math.max(maxGold, currGold);

            // Search for gold in each of the 4 neighbor cells
            for (int direction = 0; direction < 4; direction++) {
                int nextRow = currRow + DIRECTIONS[direction];
                int nextCol = currCol + DIRECTIONS[direction + 1];

                // If the next cell is in the matrix, has gold,
                // and has not been visited, add it to the queue
                if (nextRow >= 0 && nextRow < rows && nextCol >= 0 && nextCol < cols &&
                        grid[nextRow][nextCol] != 0 &&
                        !currVis.contains(nextRow + "," + nextCol)) {
                    
                    currVis.add(nextRow + "," + nextCol);
                    Set<String> copyVis = new HashSet<>(currVis);
                    queue.offer(new Pair<>(new int[] { nextRow, nextCol, 
                                           currGold + grid[nextRow][nextCol]}, copyVis));
                    currVis.remove(nextRow + "," + nextCol);

                }
            }
        }
        return maxGold;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1219_PathWithMaximumGold_Approach1Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1219_path_with_maximum_gold/java/Solution1219_PathWithMaximumGold_Approach1Test.java)
- [`Solution1219_PathWithMaximumGold_Approach2Test.java`](../../../../../../test/java/leetcode/backtracking/lc_1219_path_with_maximum_gold/java/Solution1219_PathWithMaximumGold_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
