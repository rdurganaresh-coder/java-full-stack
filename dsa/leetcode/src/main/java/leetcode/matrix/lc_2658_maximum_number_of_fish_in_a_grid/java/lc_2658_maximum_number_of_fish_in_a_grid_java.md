<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2658 — Maximum Number of Fish in a Grid

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2658** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Union-Find, Matrix | [`Solution2658_MaximumNumberOfFishInAGrid_Approach1.java`](./Solution2658_MaximumNumberOfFishInAGrid_Approach1.java) · [`Solution2658_MaximumNumberOfFishInAGrid_Approach2.java`](./Solution2658_MaximumNumberOfFishInAGrid_Approach2.java) · [`Solution2658_MaximumNumberOfFishInAGrid_Approach3.java`](./Solution2658_MaximumNumberOfFishInAGrid_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-fish-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D matrix `grid` of size `m x n`, where `(r, c)` represents:

  * A **land** cell if `grid[r][c] = 0`, or
  * A **water** cell containing `grid[r][c]` fish, if `grid[r][c] > 0`.



A fisher can start at any **water** cell `(r, c)` and can do the following operations any number of times:

  * Catch all the fish at cell `(r, c)`, or
  * Move to any adjacent **water** cell.



Return _the**maximum** number of fish the fisher can catch if he chooses his starting cell optimally, or _`0` if no water cell exists.

An **adjacent** cell of the cell `(r, c)`, is one of the cells `(r, c + 1)`, `(r, c - 1)`, `(r + 1, c)` or `(r - 1, c)` if it exists.

**Example 1:**

![](./images/lc_2658_maximum_number_of_fish_in_a_grid_img1.png)
    
    
    **Input:** grid = [[0,2,1,0],[4,0,0,3],[1,0,0,4],[0,3,2,0]]
    **Output:** 7
    **Explanation:** The fisher can start at cell (1,3) and collect 3 fish, then move to cell (2,3) and collect 4 fish.
    

**Example 2:**

![](./images/lc_2658_maximum_number_of_fish_in_a_grid_img2.png)
    
    
    **Input:** grid = [[1,0,0,0],[0,0,0,0],[0,0,0,0],[0,0,0,1]]
    **Output:** 1
    **Explanation:** The fisher can start at cells (0,0) or (3,3) and collect a single fish. 
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10`
  * `0 <= grid[i][j] <= 10`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2658_MaximumNumberOfFishInAGrid_Approach1.java`](./Solution2658_MaximumNumberOfFishInAGrid_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Please Upvote as it really motivates me \uD83C\uDD99\uD83C\uDD99\uD83C\uDD99**

**Intuition & Approach**

<!-- Describe your approach to solving the problem. -->
**\u2022\tWe are given a 2D matrix grid representing land cells and water cells containing fish.**

**\u2022\tWe need to find the maximum number of fish that can be caught by a fisher starting from any water cell.**

**\u2022\tWe can start by iterating over all water cells in the grid and using a depth-first search (DFS) to explore all adjacent water cells and calculate the maximum number of fish that can be caught starting from that cell.**

**\u2022\tIn the DFS, we start with the current water cell and explore all adjacent water cells using a 2D array  dr that contains the four possible directions. For each adjacent water cell, we calculate the total number of fish that can be caught starting from the current cell and add it to the maximum number of fish caught so far. We also remove each water cell from the map as we visit it to avoid visiting the same cell twice.**

**\u2022\tWe keep track of the maximum number of fish caught so far and return it as the answer.**

**\u2022\tSince we explore each water cell in the grid only once and perform constant time operations for each cell, the time complexity of this solution is O(n), where n is the total number of cells in the grid.**

**\u2022\tWe can also optimize the solution by using memoization to avoid recomputing the maximum number of fish caught starting from a water cell that has already been visited.**

**Please Upvote as it really motivates me \uD83C\uDD99\uD83C\uDD99\uD83C\uDD99**

**BFS**

We start by iterating over all water cells in the grid and checking if they contain fish. If a water cell contains fish, we add it to a queue and start the BFS. We also set the value of the current water cell to 0 to mark it as visited.

In the BFS, we explore all adjacent water cells using two arrays  dr and  dc that contain the four possible directions. For each adjacent water cell, we add the number of fish it contains to the total number of fish caught so far and mark it as visited by setting its value to 0. We also add it to the queue to explore its adjacent water cells in the next iteration.

After the BFS is complete, we update the maximum number of fish caught so far and continue iterating over the remaining water cells.

Since we explore each water cell in the grid only once and perform constant time operations for each cell, the time complexity of this solution is O(n), where n is the total number of cells in the grid.

**Please Upvote\uD83D\uDC4D\uD83D\uDC4D**

Thanks for visiting my solution.\uD83D\uDE0A Keep Learning
https://leetcode.com/problems/maximum-number-of-fish-in-a-grid/solutions/3466649/day-394-100-0ms-python-java-c-explained-approach/
It\'s a simple way to show your appreciation and
keep me motivated. Thank you! \uD83D\uDE0A

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-fish-in-a-grid/solutions/3466649/)_

```java
import java.util.*;

public class Solution2658_MaximumNumberOfFishInAGrid_Approach1 {

    // Helper function to count the number of fishes in a connected component
    private int calculateFishes(
        int[][] grid,
        boolean[][] visited,
        int row,
        int col
    ) {
        // Check boundary conditions, water cells, or already visited cells
        if (
            row < 0 ||
            row >= grid.length ||
            col < 0 ||
            col >= grid[0].length ||
            grid[row][col] == 0 ||
            visited[row][col]
        ) {
            return 0;
        }

        // Mark the current cell as visited
        visited[row][col] = true;

        // Accumulate the fish count from the current cell and its neighbors
        return (
            grid[row][col] +
            calculateFishes(grid, visited, row, col + 1) +
            calculateFishes(grid, visited, row, col - 1) +
            calculateFishes(grid, visited, row + 1, col) +
            calculateFishes(grid, visited, row - 1, col)
        );
    }

    public int findMaxFish(int[][] grid) {
        int rows = grid.length, cols = grid[0].length;
        int maxFishCount = 0;

        // A 2D array to track visited cells
        boolean[][] visited = new boolean[rows][cols];

        // Iterate through all cells in the grid
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                // Start a DFS for unvisited land cells (fish available)
                if (grid[row][col] > 0 && !visited[row][col]) {
                    maxFishCount = Math.max(
                        maxFishCount,
                        calculateFishes(grid, visited, row, col)
                    );
                }
            }
        }

        // Return the maximum fish count found
        return maxFishCount;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2658_MaximumNumberOfFishInAGrid_Approach2.java`](./Solution2658_MaximumNumberOfFishInAGrid_Approach2.java)

```java
import java.util.*;

public class Solution2658_MaximumNumberOfFishInAGrid_Approach2 {

    // Function to perform BFS and count fishes in the connected component
    private int countFishes(
        int[][] grid,
        boolean[][] visited,
        int row,
        int col
    ) {
        int numRows = grid.length, numCols = grid[0].length, fishCount = 0;
        Queue<int[]> q = new LinkedList<>();
        q.add(new int[] { row, col });
        visited[row][col] = true;

        // Directions for exploring up, down, left, right
        int[] rowDirections = { 0, 0, 1, -1 };
        int[] colDirections = { 1, -1, 0, 0 };

        // BFS traversal
        while (!q.isEmpty()) {
            int[] cell = q.poll();
            row = cell[0];
            col = cell[1];
            fishCount += grid[row][col];

            // Exploring all four directions
            for (int i = 0; i < 4; i++) {
                int newRow = row + rowDirections[i];
                int newCol = col + colDirections[i];
                if (
                    0 <= newRow &&
                    newRow < numRows &&
                    0 <= newCol &&
                    newCol < numCols &&
                    grid[newRow][newCol] != 0 &&
                    !visited[newRow][newCol]
                ) {
                    q.add(new int[] { newRow, newCol });
                    visited[newRow][newCol] = true;
                }
            }
        }
        return fishCount;
    }

    // Function to find the maximum number of fishes
    public int findMaxFish(int[][] grid) {
        int numRows = grid.length, numCols = grid[0].length, result = 0;
        boolean[][] visited = new boolean[numRows][numCols];

        // Iterating through the entire grid
        for (int i = 0; i < numRows; i++) {
            for (int j = 0; j < numCols; j++) {
                if (grid[i][j] != 0 && !visited[i][j]) {
                    result = Math.max(result, countFishes(grid, visited, i, j));
                }
            }
        }
        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2658_MaximumNumberOfFishInAGrid_Approach3.java`](./Solution2658_MaximumNumberOfFishInAGrid_Approach3.java)

```java
import java.util.*;

public class Solution2658_MaximumNumberOfFishInAGrid_Approach3 {

    // Helper function to find the root of a component
    private int findParent(int[] parent, int cellIndex) {
        if (parent[cellIndex] == cellIndex) {
            return cellIndex;
        }
        return parent[cellIndex] = findParent(parent, parent[cellIndex]); // Path compression
    }

    // Helper function to union two components
    private void unionComponents(
        int[] parent,
        int[] componentSize,
        int[] totalFish,
        int cellIndex1,
        int cellIndex2
    ) {
        int root1 = findParent(parent, cellIndex1);
        int root2 = findParent(parent, cellIndex2);

        if (root1 != root2) {
            // Union by size to optimize tree height
            if (componentSize[root1] < componentSize[root2]) {
                int temp = root1;
                root1 = root2;
                root2 = temp;
            }
            parent[root2] = root1;
            componentSize[root1] += componentSize[root2];
            totalFish[root1] += totalFish[root2];
        }
    }

    public int findMaxFish(int[][] grid) {
        int rowCount = grid.length, columnCount = grid[0].length;
        int totalCells = rowCount * columnCount;

        // Initialize Union-Find structures
        int[] parent = new int[totalCells];
        int[] componentSize = new int[totalCells];
        int[] totalFish = new int[totalCells];

        for (int cellIndex = 0; cellIndex < totalCells; cellIndex++) {
            parent[cellIndex] = cellIndex; // Set initial parent for each cell
            componentSize[cellIndex] = 1; // Set initial size for each cell component
        }

        // Set initial fish count for each cell
        for (int row = 0; row < rowCount; row++) {
            for (int column = 0; column < columnCount; column++) {
                int cellIndex = row * columnCount + column;
                totalFish[cellIndex] = grid[row][column];
            }
        }

        // Direction vectors for neighbors (right, left, down, up)
        int[] deltaRow = { 0, 0, 1, -1 }, deltaColumn = { 1, -1, 0, 0 };

        // Merge connected components
        for (int row = 0; row < rowCount; row++) {
            for (int column = 0; column < columnCount; column++) {
                if (grid[row][column] > 0) { // Process only water cells with fish
                    int cellIndex = row * columnCount + column;
                    for (int direction = 0; direction < 4; direction++) {
                        int neighborRow = row + deltaRow[direction];
                        int neighborColumn = column + deltaColumn[direction];
                        if (
                            neighborRow >= 0 &&
                            neighborRow < rowCount &&
                            neighborColumn >= 0 &&
                            neighborColumn < columnCount &&
                            grid[neighborRow][neighborColumn] > 0
                        ) {
                            int neighborIndex =
                                neighborRow * columnCount + neighborColumn;
                            unionComponents(
                                parent,
                                componentSize,
                                totalFish,
                                cellIndex,
                                neighborIndex
                            );
                        }
                    }
                }
            }
        }

        // Find the maximum fish in any component
        int maxFish = 0;
        for (int cellIndex = 0; cellIndex < totalCells; cellIndex++) {
            if (findParent(parent, cellIndex) == cellIndex) { // Check if cellIndex is a root
                maxFish = Math.max(maxFish, totalFish[cellIndex]);
            }
        }
        return maxFish;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2658_MaximumNumberOfFishInAGrid_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_2658_maximum_number_of_fish_in_a_grid/java/Solution2658_MaximumNumberOfFishInAGrid_Approach1Test.java)
- [`Solution2658_MaximumNumberOfFishInAGrid_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_2658_maximum_number_of_fish_in_a_grid/java/Solution2658_MaximumNumberOfFishInAGrid_Approach2Test.java)
- [`Solution2658_MaximumNumberOfFishInAGrid_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_2658_maximum_number_of_fish_in_a_grid/java/Solution2658_MaximumNumberOfFishInAGrid_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
