<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2290 — Minimum Obstacle Removal to Reach Corner

### *Graphs & Shortest Path · Array, Breadth-First Search, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path, 0-1 BFS, Dijkstra's Algorithm*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2290** | 🔴 Hard | Array, Breadth-First Search, Graph Theory, Heap (Priority Queue), Matrix, Shortest Path, 0-1 BFS, Dijkstra's Algorithm | [`Solution2290_MinimumObstacleRemovalToReachCorner_Approach1.java`](./Solution2290_MinimumObstacleRemovalToReachCorner_Approach1.java) · [`Solution2290_MinimumObstacleRemovalToReachCorner_Approach2.java`](./Solution2290_MinimumObstacleRemovalToReachCorner_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer array `grid` of size `m x n`. Each cell has one of two values:

  * `0` represents an **empty** cell,
  * `1` represents an **obstacle** that may be removed.



You can move up, down, left, or right from and to an empty cell.

Return _the**minimum** number of **obstacles** to **remove** so you can move from the upper left corner _`(0, 0)`_to the lower right corner_`(m - 1, n - 1)`.

**Example 1:**

![](./images/lc_2290_minimum_obstacle_removal_to_reach_corner_img1.png)
    
    
    **Input:** grid = [[0,1,1],[1,1,0],[1,1,0]]
    **Output:** 2
    **Explanation:** We can remove the obstacles at (0, 1) and (0, 2) to create a path from (0, 0) to (2, 2).
    It can be shown that we need to remove at least 2 obstacles, so we return 2.
    Note that there may be other ways to remove 2 obstacles to create a path.
    

**Example 2:**

![](./images/lc_2290_minimum_obstacle_removal_to_reach_corner_img2.png)
    
    
    **Input:** grid = [[0,1,0,0,0],[0,1,0,1,0],[0,0,0,1,0]]
    **Output:** 0
    **Explanation:** We can move from (0, 0) to (2, 4) without removing any obstacles, so we return 0.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10^5`
  * `2 <= m * n <= 10^5`
  * `grid[i][j]` is either `0` **or** `1`.
  * `grid[0][0] == grid[m - 1][n - 1] == 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2290_MinimumObstacleRemovalToReachCorner_Approach1.java`](./Solution2290_MinimumObstacleRemovalToReachCorner_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

While giving the contest the first intuition which came to my mind is dp. Yes, Off-course after solving a bunch of dp problems in the beginning I am also the person who wants to see dp everywhere.

So, Here is my code for using dp which failed 2nd test case though. But still, I have written something which I can analyze.

**But It didn\'t work.**
**Why?**

since once I store the result of (i,j) using path let\'s say "*path*" then whenever I again come to (i,j), I just used the already saved result. So here is what my code assumes once we get the result for (i,j) then it\'s the optimal. But there is the possibility that a path from a different *path* that contributed to saving the dp result will be coming with less cost(i.e. cost == the number of blockers that needs to remove). That\'s why it\'s failed.

**Ok so let\'s try another way**
So at this point of time, I was confirmed that, dp wouldn\'t help here. So what next I can try?
Since from (0,0) to (n-1,m-1) I can have multiple paths and I need the path which has the minimum number of blockers(not exactly the path just count). So yeah here I thought let\'s do bfs so that each path will be running in the queue with their context and wouldn\'t merge as in dp.

So here is the BFS code :

**But again this code is given tle.**
**Why?**

So after doing analysis, I come to the point that, I was checking for any node (newI, newJ) which is going to be added to the queue that is, whether it is increasing the blocker count that I have already achieved for this node or not? Yeah, this is right and I should do that. But I skipped that If the same node (newI, newJ) is already in the queue with the greater number of blockers that we\'re getting now.
So why this is making an issue?
Since the node in the queue must be removed because we got a path to reach the (newI, newJ) with less blocker. If we don\'t remove this path this path again will start adding the node in the queue which gives the result as TLE.
ok so now let\'s update it.

**Aaahhha it\'s accepted**
Later when I came to the discussion page and read some code. Then I remember this code is most likely the Dijkstra algorithm.
**So morel is**

Instead of remembering the Algorithms just understand the actual concept and the problem for which any algorithms are made. Later in the future, you\'ll be building the same algorithms again and again without remembering.

Happy coding!

_Explanation source: [original post](https://leetcode.com/problems/minimum-obstacle-removal-to-reach-corner/solutions/2086036/)_

```java
import java.util.*;

public class Solution2290_MinimumObstacleRemovalToReachCorner_Approach1 {

    // Directions for movement: right, left, down, up
    private final int[][] directions = {
        { 0, 1 },
        { 0, -1 },
        { 1, 0 },
        { -1, 0 },
    };

    public int minimumObstacles(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        int[][] minObstacles = new int[m][n];

        // Initialize all cells with a large value, representing unvisited cells
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                minObstacles[i][j] = Integer.MAX_VALUE;
            }
        }

        // Start from the top-left corner, accounting for its obstacle value
        minObstacles[0][0] = grid[0][0];

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        // Add the starting cell to the priority queue
        pq.add(new int[] { minObstacles[0][0], 0, 0 });

        while (!pq.isEmpty()) {
            // Process the cell with the fewest obstacles removed so far
            int[] current = pq.poll();
            int obstacles = current[0], row = current[1], col = current[2];

            // If we've reached the bottom-right corner, return the result
            if (row == m - 1 && col == n - 1) {
                return obstacles;
            }

            // Explore all four possible directions from the current cell
            for (int[] dir : directions) {
                int newRow = row + dir[0], newCol = col + dir[1];

                if (isValid(grid, newRow, newCol)) {
                    // Calculate the obstacles removed if moving to the new cell
                    int newObstacles = obstacles + grid[newRow][newCol];

                    // Update if we've found a path with fewer obstacles to the new cell
                    if (newObstacles < minObstacles[newRow][newCol]) {
                        minObstacles[newRow][newCol] = newObstacles;
                        pq.add(new int[] { newObstacles, newRow, newCol });
                    }
                }
            }
        }

        return minObstacles[m - 1][n - 1];
    }

    // Helper method to check if the cell is within the grid bounds
    private boolean isValid(int[][] grid, int row, int col) {
        return (
            row >= 0 && col >= 0 && row < grid.length && col < grid[0].length
        );
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2290_MinimumObstacleRemovalToReachCorner_Approach2.java`](./Solution2290_MinimumObstacleRemovalToReachCorner_Approach2.java)

```java
import java.util.*;

public class Solution2290_MinimumObstacleRemovalToReachCorner_Approach2 {

    // Directions for movement: right, left, down, up
    private final int[][] directions = {
        { 0, 1 },
        { 0, -1 },
        { 1, 0 },
        { -1, 0 },
    };

    public int minimumObstacles(int[][] grid) {
        int m = grid.length, n = grid[0].length;

        // Distance matrix to store the minimum obstacles removed to reach each cell
        int[][] minObstacles = new int[m][n];

        // Initialize all cells with a large value, representing unvisited cells
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                minObstacles[i][j] = Integer.MAX_VALUE;
            }
        }

        minObstacles[0][0] = 0;

        Deque<int[]> deque = new ArrayDeque<>();
        deque.add(new int[] { 0, 0, 0 }); // {obstacles, row, col}

        while (!deque.isEmpty()) {
            int[] current = deque.poll();
            int obstacles = current[0], row = current[1], col = current[2];

            // Explore all four possible directions from the current cell
            for (int[] dir : directions) {
                int newRow = row + dir[0], newCol = col + dir[1];

                if (
                    isValid(grid, newRow, newCol) &&
                    minObstacles[newRow][newCol] == Integer.MAX_VALUE
                ) {
                    if (grid[newRow][newCol] == 1) {
                        // If it's an obstacle, add 1 to obstacles and push to the back
                        minObstacles[newRow][newCol] = obstacles + 1;
                        deque.addLast(
                            new int[] { obstacles + 1, newRow, newCol }
                        );
                    } else {
                        // If it's an empty cell, keep the obstacle count and push to the front
                        minObstacles[newRow][newCol] = obstacles;
                        deque.addFirst(new int[] { obstacles, newRow, newCol });
                    }
                }
            }
        }

        return minObstacles[m - 1][n - 1];
    }

    // Helper method to check if the cell is within the grid bounds
    private boolean isValid(int[][] grid, int row, int col) {
        return (
            row >= 0 && col >= 0 && row < grid.length && col < grid[0].length
        );
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2290_MinimumObstacleRemovalToReachCorner_Approach1Test.java`](../../../../../../test/java/leetcode/graphs/lc_2290_minimum_obstacle_removal_to_reach_corner/java/Solution2290_MinimumObstacleRemovalToReachCorner_Approach1Test.java)
- [`Solution2290_MinimumObstacleRemovalToReachCorner_Approach2Test.java`](../../../../../../test/java/leetcode/graphs/lc_2290_minimum_obstacle_removal_to_reach_corner/java/Solution2290_MinimumObstacleRemovalToReachCorner_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
