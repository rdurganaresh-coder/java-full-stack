<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2577 — Minimum Time to Visit a Cell In a Grid

### *Graphs & Shortest Path · Array, Breadth-First Search, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2577** | 🔴 Hard | Array, Breadth-First Search, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path | [`Solution2577_MinimumTimeToVisitACellInAGrid.java`](./Solution2577_MinimumTimeToVisitACellInAGrid.java) | [Open Problem](https://leetcode.com/problems/minimum-time-to-visit-a-cell-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a `m x n` matrix `grid` consisting of **non-negative** integers where `grid[row][col]` represents the **minimum** time required to be able to visit the cell `(row, col)`, which means you can visit the cell `(row, col)` only when the time you visit it is greater than or equal to `grid[row][col]`.

You are standing in the **top-left** cell of the matrix in the `0^th` second, and you must move to **any** adjacent cell in the four directions: up, down, left, and right. Each move you make takes 1 second.

Return _the**minimum** time required in which you can visit the bottom-right cell of the matrix_. If you cannot visit the bottom-right cell, then return `-1`.

**Example 1:**

![](./images/lc_2577_minimum_time_to_visit_a_cell_in_a_grid_img1.png)
    
    
    **Input:** grid = [[0,1,3,2],[5,1,2,5],[4,3,8,6]]
    **Output:** 7
    **Explanation:** One of the paths that we can take is the following:
    - at t = 0, we are on the cell (0,0).
    - at t = 1, we move to the cell (0,1). It is possible because grid[0][1] <= 1.
    - at t = 2, we move to the cell (1,1). It is possible because grid[1][1] <= 2.
    - at t = 3, we move to the cell (1,2). It is possible because grid[1][2] <= 3.
    - at t = 4, we move to the cell (1,1). It is possible because grid[1][1] <= 4.
    - at t = 5, we move to the cell (1,2). It is possible because grid[1][2] <= 5.
    - at t = 6, we move to the cell (1,3). It is possible because grid[1][3] <= 6.
    - at t = 7, we move to the cell (2,3). It is possible because grid[2][3] <= 7.
    The final time is 7. It can be shown that it is the minimum time possible.
    

**Example 2:**

![](./images/lc_2577_minimum_time_to_visit_a_cell_in_a_grid_img2.png)
    
    
    **Input:** grid = [[0,2,4],[3,2,1],[1,0,4]]
    **Output:** -1
    **Explanation:** There is no path from the top left to the bottom-right cell.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `2 <= m, n <= 1000`
  * `4 <= m * n <= 10^5`
  * `0 <= grid[i][j] <= 10^5`
  * `grid[0][0] == 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2577_MinimumTimeToVisitACellInAGrid.java`](./Solution2577_MinimumTimeToVisitACellInAGrid.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

We want to find minimum time to reach bottom right cell. We\'ll have to traverse the matrix as the time in each cell allows. We can use a priority queue to keep track of time.
Some things to keep in mind:
1. If we can not move to the neighboring cells from starting position we can not move anywhere in the matrix hence answer is -1.
2. But if we can move to the neighboring cells from starting position, we can move anywhere in the matrix. We can wait by playing "ping pong" between previous cell and current cell till a neighboring cell opens up.

**Approach**

* If `grid[0][1] > 1 and grid[1][0] > 1` we can not move anywhere from cell `grid[0][0]` hence answer is `-1`
* Use priority queue to find next cell with minimum time to move to it
* If time for a neighbor (target) cell is > 1 + time for current cell. We can not directly move to target cell. We will have to "ping pong" between previous cell and current cell. When playing ping pong between previous and current cell there can be two cases.
    * Let\'s say time for target cell is 4 and current time is 2, difference = 2 (even).
        * Move to prev cell, time = 3
        * Move to curr cell, time = 4
        * Move to target cell, time = 5.
        * Hence we reach target cell with time: **target cell time + 1** when difference between target cell time and curr cell time is even.
    * Let\'s say time for target cell is 5 and current time is 2, difference = 3 (odd).
        * Move to prev cell, time = 3
        * Move to curr cell, time = 4
        * Move to target cell, time = 5.
        * Hence we reach target cell with time: target cell time when difference between target cell time and curr cell time is odd.
    * This "ping pong" is captured in the `wait` variable in the code

**Complexity**

- Time complexity: `O(mnlog(mn))`

- Space complexity: `O(mn)`

_Explanation source: [original post](https://leetcode.com/problems/minimum-time-to-visit-a-cell-in-a-grid/solutions/3230800/)_

```java
import java.util.*;

public class Solution2577_MinimumTimeToVisitACellInAGrid {

    public int minimumTime(int[][] grid) {
        // If both initial moves require more than 1 second, impossible to proceed
        if (grid[0][1] > 1 && grid[1][0] > 1) {
            return -1;
        }

        int rows = grid.length, cols = grid[0].length;
        // Possible movements: down, up, right, left
        int[][] directions = { { 1, 0 }, { -1, 0 }, { 0, 1 }, { 0, -1 } };
        boolean[][] visited = new boolean[rows][cols];

        // Priority queue stores {time, row, col}
        // Ordered by minimum time to reach each cell
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) ->
            Integer.compare(a[0], b[0])
        );
        pq.add(new int[] { grid[0][0], 0, 0 });

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int time = curr[0], row = curr[1], col = curr[2];

            // Check if reached target
            if (row == rows - 1 && col == cols - 1) {
                return time;
            }

            // Skip if cell already visited
            if (visited[row][col]) {
                continue;
            }
            visited[row][col] = true;

            // Try all four directions
            for (int[] d : directions) {
                int nextRow = row + d[0], nextCol = col + d[1];
                if (!isValid(visited, nextRow, nextCol)) {
                    continue;
                }

                // Calculate the wait time needed to move to next cell
                int waitTime = ((grid[nextRow][nextCol] - time) % 2 == 0)
                    ? 1
                    : 0;
                int nextTime = Math.max(
                    grid[nextRow][nextCol] + waitTime,
                    time + 1
                );
                pq.add(new int[] { nextTime, nextRow, nextCol });
            }
        }
        return -1;
    }

    // Checks if given cell coordinates are valid and unvisited
    private boolean isValid(boolean[][] visited, int row, int col) {
        return (
            row >= 0 &&
            col >= 0 &&
            row < visited.length &&
            col < visited[0].length &&
            !visited[row][col]
        );
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2577_MinimumTimeToVisitACellInAGridTest.java`](../../../../../../test/java/leetcode/graphs/lc_2577_minimum_time_to_visit_a_cell_in_a_grid/java/Solution2577_MinimumTimeToVisitACellInAGridTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
