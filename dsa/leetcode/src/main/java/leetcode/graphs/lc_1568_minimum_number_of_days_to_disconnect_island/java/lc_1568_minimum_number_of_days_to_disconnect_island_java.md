<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1568 — Minimum Number of Days to Disconnect Island

### *Graphs & Shortest Path · Array, Depth-First Search, Breadth-First Search, Matrix, Strongly Connected Component, Articulation Point*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1568** | 🔴 Hard | Array, Depth-First Search, Breadth-First Search, Matrix, Strongly Connected Component, Articulation Point | [`Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1.java`](./Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1.java) · [`Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2.java`](./Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2.java) · [`Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach3.java`](./Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-days-to-disconnect-island/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary grid `grid` where `1` represents land and `0` represents water. An **island** is a maximal **4-directionally** (horizontal or vertical) connected group of `1`'s.

The grid is said to be **connected** if we have **exactly one island** , otherwise is said **disconnected**.

In one day, we are allowed to change **any** single land cell `(1)` into a water cell `(0)`.

Return _the minimum number of days to disconnect the grid_.

**Example 1:**

![](./images/lc_1568_minimum_number_of_days_to_disconnect_island_img1.jpg)
    
    
    **Input:** grid = [[0,1,1,0],[0,1,1,0],[0,0,0,0]]
    
    **Output:** 2
    **Explanation:** We need at least 2 days to get a disconnected grid.
    Change land grid[1][1] and grid[0][2] to water and get 2 disconnected island.
    

**Example 2:**

![](./images/lc_1568_minimum_number_of_days_to_disconnect_island_img2.jpg)
    
    
    **Input:** grid = [[1,1]]
    **Output:** 2
    **Explanation:** Grid of full water is also disconnected ([[1,1]] -> [[0,0]]), 0 islands.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 30`
  * `grid[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1.java`](./Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Problem Statement**

We are given an `m x n` binary grid `grid` where `1` represents land and `0` represents water. An island is defined as a maximal 4-directionally connected group of `1\'s`. The grid is considered connected if there is exactly one island; otherwise, it is disconnected.

Our task is to determine the minimum number of days required to disconnect the grid by changing any single land cell (`1`) into a water cell (`0`).

**Intuition**

First of all, looking at the problem statement, we can observe that we need to make the grid disconnected by turning some land cells into water. If the grid has more than one island initially, it is already disconnected, and no further steps are required. However, if it is connected, we need to figure out the minimum number of days required to disconnect it. So, I decided to use Depth-First Search (DFS) to count the number of islands. If we remove land cells and recheck the number of islands, we can figure out the minimum days needed to achieve a disconnected grid.

**Approach**

**Step 1: **Initial Check for Connectivity**

   - Before diving into removing any land cells, first, I checked if the grid is already disconnected by counting the number of islands. This was done using a DFS traversal. If the grid is already disconnected (i.e., it has more than one island), then no days are needed, and we can return 0 immediately.

**Step 2: **Try Removing Each Land Cell**

   - Since the grid might still be connected, I decided to try removing each land cell one by one. For every land cell `(i, j)`, I temporarily changed it to water (`grid[i][j] = 0`) and then rechecked the number of islands using DFS. If the grid becomes disconnected after removing a single cell, it means we only needed one day to achieve this, and I can return 1. If removing a single cell doesn\'t work, I restored the cell back to land (`grid[i][j] = 1`) and moved on to the next cell.

**Step 3: **Handling Cases Where One Day Is Not Enough**

   - If removing a single land cell is not enough to disconnect the grid, I realized that it would require at least 2 days. This is because a fully connected grid of land cells always needs two changes to disconnect.

**Example**

Let\'s walk through an example with `grid = [[0,1,1,0],[0,1,1,0],[0,0,0,0]]`:

- **Step 1**:
  - First, I checked if the grid is already disconnected. It was not; the grid had one large island.

- **Step 2**:
  - Then, I began testing each land cell. For instance, by removing the cell at `grid[1][1]`, the grid still remained connected. But when I removed `grid[0][2]`, the grid split into two islands, making it disconnected. So, in this case, I found that it took at least 2 days to disconnect the grid.

**Complexity**

- **Time Complexity**: `O(m * n * (m + n))` where `m` and `n` are the dimensions of the grid. The DFS operation, which checks the number of islands, is run for each cell.

- **Space Complexity**: `O(m * n)` which accounts for the space used by the DFS stack and the grid itself.

**Please feel free to upvote if you found it useful. Happy coding!**

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-days-to-disconnect-island/solutions/5619109/)_

```java
import java.util.*;

public class Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1 {

    // Directions for adjacent cells: right, left, down, up
    private static final int[][] DIRECTIONS = {
        { 0, 1 },
        { 0, -1 },
        { 1, 0 },
        { -1, 0 },
    };

    public int minDays(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // Count initial islands
        int initialIslandCount = countIslands(grid);

        // Already disconnected or no land
        if (initialIslandCount != 1) {
            return 0;
        }

        // Try removing each land cell
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (grid[row][col] == 0) continue; // Skip water

                // Temporarily change to water
                grid[row][col] = 0;
                int newIslandCount = countIslands(grid);

                // Check if disconnected
                if (newIslandCount != 1) return 1;

                // Revert change
                grid[row][col] = 1;
            }
        }

        return 2;
    }

    private int countIslands(int[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        boolean[][] visited = new boolean[rows][cols];
        int islandCount = 0;

        // Iterate through all cells
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                // Found new island
                if (!visited[row][col] && grid[row][col] == 1) {
                    exploreIsland(grid, row, col, visited);
                    islandCount++;
                }
            }
        }
        return islandCount;
    }

    // Helper method to explore all cells of an island
    private void exploreIsland(
        int[][] grid,
        int row,
        int col,
        boolean[][] visited
    ) {
        visited[row][col] = true;

        // Check all adjacent cells
        for (int[] direction : DIRECTIONS) {
            int newRow = row + direction[0];
            int newCol = col + direction[1];
            // Explore if valid land cell
            if (isValidLandCell(grid, newRow, newCol, visited)) {
                exploreIsland(grid, newRow, newCol, visited);
            }
        }
    }

    private boolean isValidLandCell(
        int[][] grid,
        int row,
        int col,
        boolean[][] visited
    ) {
        int rows = grid.length;
        int cols = grid[0].length;
        // Check bounds, land, and not visited
        return (
            row >= 0 &&
            col >= 0 &&
            row < rows &&
            col < cols &&
            grid[row][col] == 1 &&
            !visited[row][col]
        );
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2.java`](./Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2.java)

```java
import java.util.*;

public class Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2 {

    // Directions for adjacent cells: right, down, left, up
    private static final int[][] DIRECTIONS = {
        { 0, 1 },
        { 1, 0 },
        { 0, -1 },
        { -1, 0 },
    };

    public int minDays(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        ArticulationPointInfo apInfo = new ArticulationPointInfo(false, 0);
        int landCells = 0, islandCount = 0;

        // Arrays to store information for each cell
        int[][] discoveryTime = new int[rows][cols]; // Time when a cell is first discovered
        int[][] lowestReachable = new int[rows][cols]; // Lowest discovery time reachable from the subtree rooted at
        // this cell
        int[][] parentCell = new int[rows][cols]; // Parent of each cell in DFS tree

        // Initialize arrays with default values
        for (int i = 0; i < rows; i++) {
            Arrays.fill(discoveryTime[i], -1);
            Arrays.fill(lowestReachable[i], -1);
            Arrays.fill(parentCell[i], -1);
        }

        // Traverse the grid to find islands and articulation points
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    landCells++;
                    if (discoveryTime[i][j] == -1) { // If not yet visited
                        // Start DFS for a new island
                        findArticulationPoints(
                            grid,
                            i,
                            j,
                            discoveryTime,
                            lowestReachable,
                            parentCell,
                            apInfo
                        );
                        islandCount++;
                    }
                }
            }
        }

        // Determine the minimum number of days to disconnect the grid
        if (islandCount == 0 || islandCount >= 2) return 0; // Already disconnected or no land
        if (landCells == 1) return 1; // Only one land cell
        if (apInfo.hasArticulationPoint) return 1; // An articulation point exists
        return 2; // Need to remove any two land cells
    }

    private void findArticulationPoints(
        int[][] grid,
        int row,
        int col,
        int[][] discoveryTime,
        int[][] lowestReachable,
        int[][] parentCell,
        ArticulationPointInfo apInfo
    ) {
        int rows = grid.length, cols = grid[0].length;
        discoveryTime[row][col] = apInfo.time;
        apInfo.time++;
        lowestReachable[row][col] = discoveryTime[row][col];
        int children = 0;

        // Explore all adjacent cells
        for (int[] direction : DIRECTIONS) {
            int newRow = row + direction[0];
            int newCol = col + direction[1];
            if (isValidLandCell(grid, newRow, newCol)) {
                if (discoveryTime[newRow][newCol] == -1) {
                    children++;
                    parentCell[newRow][newCol] = row * cols + col; // Set parent
                    findArticulationPoints(
                        grid,
                        newRow,
                        newCol,
                        discoveryTime,
                        lowestReachable,
                        parentCell,
                        apInfo
                    );

                    // Update lowest reachable time
                    lowestReachable[row][col] = Math.min(
                        lowestReachable[row][col],
                        lowestReachable[newRow][newCol]
                    );

                    // Check for articulation point condition
                    if (
                        lowestReachable[newRow][newCol] >=
                            discoveryTime[row][col] &&
                        parentCell[row][col] != -1
                    ) {
                        apInfo.hasArticulationPoint = true;
                    }
                } else if (newRow * cols + newCol != parentCell[row][col]) {
                    // Update lowest reachable time for back edge
                    lowestReachable[row][col] = Math.min(
                        lowestReachable[row][col],
                        discoveryTime[newRow][newCol]
                    );
                }
            }
        }

        // Root of DFS tree is an articulation point if it has more than one child
        if (parentCell[row][col] == -1 && children > 1) {
            apInfo.hasArticulationPoint = true;
        }
    }

    // Check if the given cell is a valid land cell
    private boolean isValidLandCell(int[][] grid, int row, int col) {
        int rows = grid.length, cols = grid[0].length;
        return (
            row >= 0 &&
            col >= 0 &&
            row < rows &&
            col < cols &&
            grid[row][col] == 1
        );
    }

    private class ArticulationPointInfo {

        boolean hasArticulationPoint;
        int time;

        ArticulationPointInfo(boolean hasArticulationPoint, int time) {
            this.hasArticulationPoint = hasArticulationPoint;
            this.time = time;
        }
    }
}
```

### 💡 Approach 3: NeetCode Optimal Java — [`Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach3.java`](./Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach3.java)

```java
import java.util.*;

/*------------------------------------
  Time complexity: (m*n)^2
  Space complexity: (m*n)
------------------------------------*/  

public class Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach3 {
    public int minDays(int[][] grid) {
        if(count_lands(grid) != 1)
            return 0;

        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[r].length; c++){
                if(grid[r][c] == 0)
                    continue;

                grid[r][c] = 0;
                if(count_lands(grid) != 1)
                    return 1;

                grid[r][c] = 1;        
            }
        }

        return 2;
    }
    private void dfs(int[][] grid, int r, int c, Set<String> visited){
        if(r < 0 || c < 0 || r >= grid.length || c >= grid[r].length || grid[r][c] == 0)
            return;

        String pos = r + "," + c;
        if(visited.contains(pos))
            return;

        visited.add(pos);

        dfs(grid, r+1, c, visited);    
        dfs(grid, r, c+1, visited);    
        dfs(grid, r-1, c, visited);    
        dfs(grid, r, c-1, visited);    
    }
    
    private int count_lands(int[][] grid){
        Set<String> visited = new HashSet<>();
        int count = 0;

        for(int r = 0; r < grid.length; r++){
            for(int c = 0; c < grid[r].length; c++){
                if(grid[r][c] == 1 && !visited.contains(r + "," + c)){
                    dfs(grid, r, c, visited);
                    count += 1;
                }
            }
        }

        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_1568_minimum_number_of_days_to_disconnect_island/java/Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach1Test.java)
- [`Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_1568_minimum_number_of_days_to_disconnect_island/java/Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach2Test.java)
- [`Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach3Test.java`](../../../../../../test/java/leetcode/graphs/lc_1568_minimum_number_of_days_to_disconnect_island/java/Solution1568_MinimumNumberOfDaysToDisconnectIsland_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
