<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #407 — Trapping Rain Water II

### *Heaps & Priority Queues · Array, Breadth-First Search, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#407** | 🔴 Hard | Array, Breadth-First Search, Heap (Priority Queue), Matrix | [`Solution0407_TrappingRainWaterIi_Approach1.java`](./Solution0407_TrappingRainWaterIi_Approach1.java) · [`Solution0407_TrappingRainWaterIi_Approach2.java`](./Solution0407_TrappingRainWaterIi_Approach2.java) · [`Solution0407_TrappingRainWaterIi_Approach3.java`](./Solution0407_TrappingRainWaterIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/trapping-rain-water-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` integer matrix `heightMap` representing the height of each unit cell in a 2D elevation map, return _the volume of water it can trap after raining_.

**Example 1:**

![](./images/lc_0407_trapping_rain_water_ii_img1.jpg)
    
    
    **Input:** heightMap = [[1,4,3,1,3,2],[3,2,1,3,2,4],[2,3,3,2,3,1]]
    **Output:** 4
    **Explanation:** After the rain, water is trapped between the blocks.
    We have two small ponds 1 and 3 units trapped.
    The total volume of water trapped is 4.
    

**Example 2:**

![](./images/lc_0407_trapping_rain_water_ii_img2.jpg)
    
    
    **Input:** heightMap = [[3,3,3,3,3],[3,2,2,2,3],[3,2,1,2,3],[3,2,2,2,3],[3,3,3,3,3]]
    **Output:** 10
    

**Constraints:**

  * `m == heightMap.length`
  * `n == heightMap[i].length`
  * `1 <= m, n <= 200`
  * `0 <= heightMap[i][j] <= 2 * 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0407_TrappingRainWaterIi_Approach1.java`](./Solution0407_TrappingRainWaterIi_Approach1.java)

```java
import java.util.*;

public class Solution0407_TrappingRainWaterIi_Approach1 {

    public int trapRainWater(int[][] heightMap) {
        // Direction arrays
        int[] dRow = { 0, 0, -1, 1 };
        int[] dCol = { -1, 1, 0, 0 };

        int numOfRows = heightMap.length;
        int numOfCols = heightMap[0].length;

        boolean[][] visited = new boolean[numOfRows][numOfCols];

        // Priority queue (min-heap) to process boundary cells in increasing height order
        PriorityQueue<Cell> boundary = new PriorityQueue<>();

        // Add the first and last column cells to the boundary and mark them as visited
        for (int i = 0; i < numOfRows; i++) {
            boundary.offer(new Cell(heightMap[i][0], i, 0));
            boundary.offer(
                new Cell(heightMap[i][numOfCols - 1], i, numOfCols - 1)
            );
            // Mark left and right boundary cells as visited
            visited[i][0] = visited[i][numOfCols - 1] = true;
        }

        // Add the first and last row cells to the boundary and mark them as visited
        for (int i = 0; i < numOfCols; i++) {
            boundary.offer(new Cell(heightMap[0][i], 0, i));
            boundary.offer(
                new Cell(heightMap[numOfRows - 1][i], numOfRows - 1, i)
            );
            // Mark top and bottom boundary cells as visited
            visited[0][i] = visited[numOfRows - 1][i] = true;
        }

        // Initialize the total water volume to 0
        int totalWaterVolume = 0;

        // Process cells in the boundary (min-heap will always pop the smallest height)
        while (!boundary.isEmpty()) {
            // Pop the cell with the smallest height from the boundary
            Cell currentCell = boundary.poll();

            int currentRow = currentCell.row;
            int currentCol = currentCell.col;
            int minBoundaryHeight = currentCell.height;

            // Explore all 4 neighboring cells
            for (int direction = 0; direction < 4; direction++) {
                // Calculate the row and column of the neighbor
                int neighborRow = currentRow + dRow[direction];
                int neighborCol = currentCol + dCol[direction];

                // Check if the neighbor is within the grid bounds and not yet visited
                if (
                    isValidCell(
                        neighborRow,
                        neighborCol,
                        numOfRows,
                        numOfCols
                    ) &&
                    !visited[neighborRow][neighborCol]
                ) {
                    // Get the height of the neighbor cell
                    int neighborHeight = heightMap[neighborRow][neighborCol];

                    // If the neighbor's height is less than the current boundary height, water can be trapped
                    if (neighborHeight < minBoundaryHeight) {
                        // Add the trapped water volume
                        totalWaterVolume += minBoundaryHeight - neighborHeight;
                    }

                    // Push the neighbor into the boundary with updated height (to prevent water leakage)
                    boundary.offer(
                        new Cell(
                            Math.max(neighborHeight, minBoundaryHeight),
                            neighborRow,
                            neighborCol
                        )
                    );
                    visited[neighborRow][neighborCol] = true;
                }
            }
        }

        // Return the total amount of trapped water
        return totalWaterVolume;
    }

    // Class to store the height and coordinates of a cell in the grid
    private static class Cell implements Comparable<Cell> {

        int height;
        int row;
        int col;

        // Constructor to initialize a cell
        public Cell(int height, int row, int col) {
            this.height = height;
            this.row = row;
            this.col = col;
        }

        // Overload the compareTo method to make the priority queue a min-heap based on height
        @Override
        public int compareTo(Cell other) {
            // Min-heap comparison
            return Integer.compare(this.height, other.height);
        }
    }

    // Helper function to check if a cell is valid (within grid bounds)
    private boolean isValidCell(
        int row,
        int col,
        int numOfRows,
        int numOfCols
    ) {
        return row >= 0 && col >= 0 && row < numOfRows && col < numOfCols;
    }
}
```

### 💡 Approach 2: 🌟31ms | Beats 51.01% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution0407_TrappingRainWaterIi_Approach2.java`](./Solution0407_TrappingRainWaterIi_Approach2.java)

#### 📝 Explanation

**🌟 Daily LeetCode Solutions + Explanation : [Join Now](https://t.me/code_with_aarzoo)**

---

---

**Approach**

1. Push all boundary cells into a **min-heap** (priority queue).
2. Mark them as visited.
3. Repeatedly pop the lowest boundary cell from the heap.
4. Check its unvisited neighbors:

   * If the neighbor is lower, water is trapped = `currentHeight - neighborHeight`.
   * Push the neighbor into the heap with updated height = `max(currentHeight, neighborHeight)`.
5. Continue until all cells are processed.

---

_Explanation source: [original post](https://leetcode.com/problems/trapping-rain-water-ii/solutions/7244248/)_

```java
import java.util.*;

import java.util.PriorityQueue;

public class Solution0407_TrappingRainWaterIi_Approach2 {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length, n = heightMap[0].length;
        if (m < 3 || n < 3)
            return 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        boolean[][] visited = new boolean[m][n];

        for (int i = 0; i < m; i++) {
            pq.offer(new int[] { heightMap[i][0], i, 0 });
            pq.offer(new int[] { heightMap[i][n - 1], i, n - 1 });
            visited[i][0] = visited[i][n - 1] = true;
        }
        for (int j = 0; j < n; j++) {
            pq.offer(new int[] { heightMap[0][j], 0, j });
            pq.offer(new int[] { heightMap[m - 1][j], m - 1, j });
            visited[0][j] = visited[m - 1][j] = true;
        }

        int result = 0;
        int[][] directions = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

        while (!pq.isEmpty()) {
            int[] cell = pq.poll();
            int height = cell[0], x = cell[1], y = cell[2];

            for (int[] dir : directions) {
                int nx = x + dir[0], ny = y + dir[1];
                if (nx >= 0 && ny >= 0 && nx < m && ny < n && !visited[nx][ny]) {
                    result += Math.max(0, height - heightMap[nx][ny]);
                    pq.offer(new int[] { Math.max(height, heightMap[nx][ny]), nx, ny });
                    visited[nx][ny] = true;
                }
            }
        }

        return result;
    }
}
```

### 💡 Approach 3: From Brute force to BFS + heap Detailed Guide | Multiple Languages ✅ — [`Solution0407_TrappingRainWaterIi_Approach3.java`](./Solution0407_TrappingRainWaterIi_Approach3.java)

#### 📝 Explanation

<!-- # Trapping Rain Water II - Editorial -->

**Trapping Rain Water II**

> *Problem link: https://leetcode.com/problems/trapping-rain-water-ii*

**What's the problem asking?**

Given an `m x n` integer matrix `heightMap` representing the height of each unit cell in a 2D elevation map, return _the volume of water it can trap after raining_.

---

**Intuition**

Imagine you're standing on a 3D terrain with walls of different heights. When it rains, water gets trapped in the valleys between these walls. The key insight? **Water can only be trapped if it's surrounded by higher ground on all sides.**

Think of it like a bucket - the water level is determined by the **lowest point on the rim**, not the highest!

The problem becomes: **How do we figure out the water level for each cell?**

---

**Approach**

**Brute Force Thinking**

For each cell, we could:
1. Find the minimum height needed to "escape" to the boundary in all directions
2. If that escape height is higher than the cell itself, water gets trapped!

**Problem:** This is super expensive! We'd need to explore every possible path for every cell. That's like $$O(m \times n \times m \times n)$$ or worse! 😱

**Optimized Solution: Work From Outside In!**

Here's the genius insight: instead of figuring out the water level for each cell independently, **start from the boundaries and work your way inward**, always processing the **lowest boundary cell first**.

Why? *Because the water level at any point is determined by the minimum height barrier around it*. By processing from the outside in, we know that when we reach a cell, we've already figured out the "barrier height" that contains it.

**Algorithm Flow**

**Why Priority Queue?**

We use a **min-heap** (priority queue with smallest element on top) because:
1. We want to process the **lowest boundary** first
2. This ensures when we reach a cell, we know the exact water level it can hold
3. The water level is determined by the minimum barrier height around it

---

**Complexity**

- **Time complexity:** $$O(m \times n \times \log(m \times n))$$
  - We process each cell exactly once: $$O(m \times n)$$
  - Each push/pop operation on the priority queue: $$O(\log(m \times n))$$
  - Total: $$O(m \times n \times \log(m \times n))$$

- **Space complexity:** $$O(m \times n)$$
  - Priority queue can hold at most $$O(m \times n)$$ cells
  - Visited array: $$O(m \times n)$$
  - Total: $$O(m \times n)$$

---

**Test Cases Walkthrough**

**Example 1: Small Ponds**

**Example 2: Central Pit**

---

**Key Takeaways**

1. **Work from outside in**: Start with boundaries and process inward
2. **Use min-heap**: Always process the lowest boundary to determine water level correctly
3. **Track barrier height**: The water level at each cell is determined by the minimum barrier around it
4. **Visited array**: Essential to avoid reprocessing cells (and infinite loops!)
5. **Update barrier height**: When adding neighbors to the queue, use `max(neighbor_height, current_barrier_height)` to maintain the correct water level

The beauty of this algorithm is that by the time we reach any interior cell, we already know the exact water level it should have!

---

_Explanation source: [original post](https://leetcode.com/problems/trapping-rain-water-ii/solutions/7245076/)_

```java
import java.util.*;

public class Solution0407_TrappingRainWaterIi_Approach3 {
    public int trapRainWater(int[][] heightMap) {
        int m = heightMap.length, n = heightMap[0].length;
        if (m <= 2 || n <= 2) return 0;

        boolean[][] visited = new boolean[m][n];
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        // push borders
        for (int i = 0; i < m; i++) {
            pq.offer(new int[]{heightMap[i][0], i, 0});
            pq.offer(new int[]{heightMap[i][n-1], i, n-1});
            visited[i][0] = visited[i][n-1] = true;
        }
        for (int j = 0; j < n; j++) {
            pq.offer(new int[]{heightMap[0][j], 0, j});
            pq.offer(new int[]{heightMap[m-1][j], m-1, j});
            visited[0][j] = visited[m-1][j] = true;
        }

        int res = 0;
        int[] dirs = {1, 0, -1, 0, 1};

        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int h = cur[0], x = cur[1], y = cur[2];

            for (int k = 0; k < 4; k++) {
                int nx = x + dirs[k], ny = y + dirs[k+1];
                if (nx < 0 || nx >= m || ny < 0 || ny >= n || visited[nx][ny]) continue;

                visited[nx][ny] = true;
                if (heightMap[nx][ny] < h) {
                    res += h - heightMap[nx][ny];
                }
                pq.offer(new int[]{Math.max(heightMap[nx][ny], h), nx, ny});
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0407_TrappingRainWaterIi_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0407_trapping_rain_water_ii/java/Solution0407_TrappingRainWaterIi_Approach1Test.java)
- [`Solution0407_TrappingRainWaterIi_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0407_trapping_rain_water_ii/java/Solution0407_TrappingRainWaterIi_Approach2Test.java)
- [`Solution0407_TrappingRainWaterIi_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_0407_trapping_rain_water_ii/java/Solution0407_TrappingRainWaterIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
