<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #2503 — Maximum Number of Points From Grid Queries

### *Heaps & Priority Queues · Array, Two Pointers, Breadth-First Search, Union-Find, Sorting, Heap (Priority Queue), Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2503** | 🔴 Hard | Array, Two Pointers, Breadth-First Search, Union-Find, Sorting, Heap (Priority Queue), Matrix | [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1.java`](./Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1.java) · [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2.java`](./Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2.java) · [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3.java`](./Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3.java) | [Open Problem](https://leetcode.com/problems/maximum-number-of-points-from-grid-queries/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid` and an array `queries` of size `k`.

Find an array `answer` of size `k` such that for each integer `queries[i]` you start in the **top left** cell of the matrix and repeat the following process:

  * If `queries[i]` is **strictly** greater than the value of the current cell that you are in, then you get one point if it is your first time visiting this cell, and you can move to any **adjacent** cell in all `4` directions: up, down, left, and right.
  * Otherwise, you do not get any points, and you end this process.



After the process, `answer[i]` is the **maximum** number of points you can get. **Note** that for each query you are allowed to visit the same cell **multiple** times.

Return _the resulting array_ `answer`.

**Example 1:**

![](./images/lc_2503_maximum_number_of_points_from_grid_queries_img1.png)
    
    
    **Input:** grid = [[1,2,3],[2,5,7],[3,5,1]], queries = [5,6,2]
    **Output:** [5,8,1]
    **Explanation:** The diagrams above show which cells we visit to get points for each query.

**Example 2:**

![](./images/lc_2503_maximum_number_of_points_from_grid_queries_img2.png)
    
    
    **Input:** grid = [[5,2,1],[1,1,2]], queries = [3]
    **Output:** [0]
    **Explanation:** We can not get any points because the value of the top left cell is already greater than or equal to 3.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `2 <= m, n <= 1000`
  * `4 <= m * n <= 10^5`
  * `k == queries.length`
  * `1 <= k <= 10^4`
  * `1 <= grid[i][j], queries[i] <= 10^6`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1.java`](./Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**SUPPORT BY UPVOTING THE POST ⬆️**

**Solution**

**Core Strategy:** Priority Queue-based Incremental Exploration
1. Sort queries to process from smallest to largest
2. Use a min-heap (priority queue) to explore cells
3. Start from top-left cell
4. For each query:
    - Expand cells with values less than current query
    - Track total reachable points
    - Mark cells as visited to prevent revisiting
    - Preserve original query order in results

**Complexity**

- Time complexity: `O(m * n * log(k) + k * log(k))`
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: `O(m * n)`

_Explanation source: [original post](https://leetcode.com/problems/maximum-number-of-points-from-grid-queries/solutions/6587849/)_

```java
import java.util.*;

public class Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1 {

    public int[] maxPoints(int[][] grid, int[] queries) {
        int rowCount = grid.length, colCount = grid[0].length;
        int[] result = new int[queries.length];
        // Directions for moving in 4 directions (right, down, left, up)
        int[][] DIRECTIONS = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

        // Iterate through each query value
        for (int queryIndex = 0; queryIndex < queries.length; queryIndex++) {
            int queryValue = queries[queryIndex];
            Queue<int[]> bfsQueue = new LinkedList<>();
            // Start BFS from the top-left corner
            bfsQueue.add(new int[] { 0, 0 });
            boolean[][] visited = new boolean[rowCount][colCount];
            // Mark the starting cell as visited
            visited[0][0] = true;
            int points = 0;

            // BFS traversal
            while (!bfsQueue.isEmpty()) {
                int queueSize = bfsQueue.size();
                for (int i = 0; i < queueSize; i++) {
                    int[] current = bfsQueue.poll();
                    int currentRow = current[0];
                    int currentCol = current[1];

                    // If the current cell's value is greater than or equal to
                    // queryValue, stop expanding from here
                    if (grid[currentRow][currentCol] >= queryValue) continue;

                    // Count the valid cell
                    points++;

                    // Explore all four possible directions
                    for (int[] direction : DIRECTIONS) {
                        int newRow = currentRow + direction[0];
                        int newCol = currentCol + direction[1];

                        // Ensure the new position is within bounds and has not
                        // been visited
                        if (
                            newRow >= 0 &&
                            newCol >= 0 &&
                            newRow < rowCount &&
                            newCol < colCount &&
                            !visited[newRow][newCol] &&
                            grid[newRow][newCol] < queryValue
                        ) {
                            bfsQueue.add(new int[] { newRow, newCol });
                            // Mark the new cell as visited
                            visited[newRow][newCol] = true;
                        }
                    }
                }
            }
            // Store the result for the current query
            result[queryIndex] = points;
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2.java`](./Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2.java)

```java
import java.util.*;

public class Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2 {

    public int[] maxPoints(int[][] grid, int[] queries) {
        int rowCount = grid.length, colCount = grid[0].length;
        int[] result = new int[queries.length];
        // Directions for movement (right, down, left, up)
        int[][] DIRECTIONS = { { 0, 1 }, { 1, 0 }, { 0, -1 }, { -1, 0 } };

        // Store queries along with their original indices to restore order
        // later
        int[][] sortedQueries = new int[queries.length][2];
        for (int index = 0; index < queries.length; index++) {
            sortedQueries[index][0] = queries[index];
            sortedQueries[index][1] = index;
        }
        // Sort queries by value in ascending order
        Arrays.sort(sortedQueries, (a, b) -> a[0] - b[0]);

        // Min-heap (priority queue) to process cells in increasing order of
        // value
        PriorityQueue<int[]> minHeap = new PriorityQueue<>(
            (a, b) -> a[0] - b[0]
        );
        boolean[][] visited = new boolean[rowCount][colCount];
        // Keeps track of the number of cells processed
        int totalPoints = 0;
        // Start from the top-left cell
        minHeap.add(new int[] { grid[0][0], 0, 0 });
        visited[0][0] = true;

        // Process queries in sorted order
        for (int[] query : sortedQueries) {
            int queryValue = query[0], queryIndex = query[1];
            // Expand the cells that are smaller than the current query value
            while (!minHeap.isEmpty() && minHeap.peek()[0] < queryValue) {
                int[] top = minHeap.poll();
                int cellValue = top[0], currentRow = top[1], currentCol =
                    top[2];
                // Increment count of valid cells
                totalPoints++;

                // Explore all four possible directions
                for (int[] dir : DIRECTIONS) {
                    int newRow = currentRow + dir[0], newCol =
                        currentCol + dir[1];

                    // Check if the new cell is within bounds and not visited
                    if (
                        newRow >= 0 &&
                        newCol >= 0 &&
                        newRow < rowCount &&
                        newCol < colCount &&
                        !visited[newRow][newCol]
                    ) {
                        minHeap.add(
                            new int[] { grid[newRow][newCol], newRow, newCol }
                        );
                        // Mark as visited
                        visited[newRow][newCol] = true;
                    }
                }
            }
            // Store the result for this query
            result[queryIndex] = totalPoints;
        }
        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3.java`](./Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3.java)

```java
import java.util.*;

public class Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3 {

    // Directions for movement (down, up, right, left)
    public static final int[][] DIRECTIONS = {
        { 1, 0 },
        { -1, 0 },
        { 0, 1 },
        { 0, -1 },
    };

    public int[] maxPoints(int[][] grid, int[] queries) {
        int queryCount = queries.length;
        int[] result = new int[queryCount];
        int rowCount = grid.length;
        int colCount = grid[0].length;

        int totalCells = rowCount * colCount;
        // Stores the minimum query value needed to reach `i` points.
        int[] thresholdForMaxPoints = new int[totalCells + 1];

        // `minValueToReach[i][j]` keeps track of the maximum value encountered
        // to reach cell (i, j), including itself.
        int[][] minValueToReach = new int[rowCount][colCount];

        // Initialize the minValueToReach array with a high value.
        for (int[] row : minValueToReach) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }
        // Start from the top-left cell.
        minValueToReach[0][0] = grid[0][0];

        // Min-heap for processing cells in increasing order of their maximum
        // encountered value.
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) ->
            Integer.compare(a[2], b[2])
        );
        minHeap.offer(new int[] { 0, 0, grid[0][0] });
        int visitedCells = 0;

        // Dijkstra's algorithm to compute minValueToReach for each cell
        while (!minHeap.isEmpty()) {
            int[] current = minHeap.poll();
            // Store the value required to reach `visitedCells` points.
            thresholdForMaxPoints[++visitedCells] = current[2];
            // Explore all possible directions.
            for (int[] direction : DIRECTIONS) {
                int newRow = current[0] + direction[0];
                int newCol = current[1] + direction[1];

                // Check if the new position is within bounds and not visited
                // before.
                if (
                    newRow >= 0 &&
                    newRow < rowCount &&
                    newCol >= 0 &&
                    newCol < colCount &&
                    minValueToReach[newRow][newCol] == Integer.MAX_VALUE
                ) {
                    // The max value encountered on the path to this cell.
                    minValueToReach[newRow][newCol] = Math.max(
                        current[2],
                        grid[newRow][newCol]
                    );

                    // Add the cell to the heap for further exploration.
                    minHeap.offer(
                        new int[] {
                            newRow,
                            newCol,
                            minValueToReach[newRow][newCol],
                        }
                    );
                }
            }
        }

        // Use binary search to determine the maximum number of points that can
        // be collected for each query.
        for (int i = 0; i < queryCount; i++) {
            int threshold = queries[i];
            int left = 0, right = totalCells;

            // Find the rightmost number of points we can collect before
            // exceeding the query threshold.
            while (left < right) {
                int mid = (left + right + 1) >>> 1;
                if (thresholdForMaxPoints[mid] < threshold) {
                    left = mid;
                } else {
                    right = mid - 1;
                }
            }

            // Return `left`.
            result[i] = left;
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_2503_maximum_number_of_points_from_grid_queries/java/Solution2503_MaximumNumberOfPointsFromGridQueries_Approach1Test.java)
- [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_2503_maximum_number_of_points_from_grid_queries/java/Solution2503_MaximumNumberOfPointsFromGridQueries_Approach2Test.java)
- [`Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_2503_maximum_number_of_points_from_grid_queries/java/Solution2503_MaximumNumberOfPointsFromGridQueries_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
