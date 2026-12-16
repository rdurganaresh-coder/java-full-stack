<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1091 — Shortest Path in Binary Matrix

### *Matrices & Grids · Array, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1091** | 🟡 Medium | Array, Breadth-First Search, Matrix | [`Solution1091_ShortestPathInBinaryMatrix_Approach1.java`](./Solution1091_ShortestPathInBinaryMatrix_Approach1.java) · [`Solution1091_ShortestPathInBinaryMatrix_Approach2.java`](./Solution1091_ShortestPathInBinaryMatrix_Approach2.java) · [`Solution1091_ShortestPathInBinaryMatrix_Approach3.java`](./Solution1091_ShortestPathInBinaryMatrix_Approach3.java) | [Open Problem](https://leetcode.com/problems/shortest-path-in-binary-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `n x n` binary matrix `grid`, return _the length of the shortest**clear path** in the matrix_. If there is no clear path, return `-1`.

A **clear path** in a binary matrix is a path from the **top-left** cell (i.e., `(0, 0)`) to the **bottom-right** cell (i.e., `(n - 1, n - 1)`) such that:

  * All the visited cells of the path are `0`.
  * All the adjacent cells of the path are **8-directionally** connected (i.e., they are different and they share an edge or a corner).



The **length of a clear path** is the number of visited cells of this path.

**Example 1:**

![](./images/lc_1091_shortest_path_in_binary_matrix_img1.png)
    
    
    **Input:** grid = [[0,1],[1,0]]
    **Output:** 2
    

**Example 2:**

![](./images/lc_1091_shortest_path_in_binary_matrix_img2.png)
    
    
    **Input:** grid = [[0,0,0],[1,1,0],[1,1,0]]
    **Output:** 4
    

**Example 3:**
    
    
    **Input:** grid = [[1,0,0],[1,1,0],[1,1,0]]
    **Output:** -1
    

**Constraints:**

  * `n == grid.length`
  * `n == grid[i].length`
  * `1 <= n <= 100`
  * `grid[i][j] is 0 or 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple BFS+Queue || Why we don't require Priority  - explained — [`Solution1091_ShortestPathInBinaryMatrix_Approach1.java`](./Solution1091_ShortestPathInBinaryMatrix_Approach1.java)

#### 📝 Explanation

**Intuition**

We are given a square grid where each cell is either:

* `0` → open (can be walked on)
* `1` → blocked (cannot be walked on)

We start from the **top-left corner** `(0,0)` and want to reach the **bottom-right corner** `(n-1, n-1)` by moving in **8 possible directions** (up, down, left, right, and all 4 diagonals).
We need to find the **minimum number of steps** to reach the end, or return `-1` if it's not possible.

The key here is:

> When we want the shortest path in an unweighted grid (every move costs the same), **Breadth-First Search (BFS)** is the best choice.

> We won't be using **PriorityQueue** , because the changing factor i.e "distance" is being incremented uniformly (+1) , unlike when weights are not uniform we use PQ , inorder to keep the node with least distance at top of the queue.
---

**Approach**

1. **Check Impossible Cases First**

   * If the starting cell `(0,0)` is blocked (`1`), we can't even start → return `-1`.
   * If the ending cell `(n-1, n-1)` is blocked, we can't finish → return `-1`.
   * If the grid is just `1x1` and the only cell is `0`, the answer is `1` because we're already at the destination.

2. **Define 8 Possible Moves**
   We can move up, down, left, right, and diagonally.
   These moves are stored in an array:

3. **BFS Setup**

   * Use a `Queue<int[]>` to store positions as `{row, col, distance}`.
   * Start from `(0,0)` with distance `1`.
   * Keep a `visited` matrix to make sure we don't visit the same cell again.

4. **BFS Traversal**

   * While the queue is not empty:

     1. Remove the first element (current position).
     2. If it’s the destination `(n-1, n-1)`, return the distance.
     3. Otherwise, try all 8 directions:

        * If the new position is inside the grid, not blocked, and not visited yet → mark as visited and add to the queue with `distance + 1`.

5. **If Queue Ends Without Reaching Destination**

   * Return `-1` because there's no path.

---

**Complexity**

* **Time Complexity:** $O(n^2)$ — In the worst case, we visit every cell once.
* **Space Complexity:** $O(n^2)$ — For the `visited` matrix and the BFS queue.

---

---

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-binary-matrix/solutions/7073498/)_

```java
import java.util.*;

public class Solution1091_ShortestPathInBinaryMatrix_Approach1 {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;

        // Step 1: Handle impossible starting and ending cases
        // If start OR end cell is blocked, no path exists
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) return -1;

        // Special case: If it's a single cell and it's open, we are already at the destination
        if (n == 1) return 1;

        // Step 2: All 8 possible directions we can move in
        // Each pair represents (rowChange, colChange)
        int[][] dirs = {
            {-1, -1}, {-1, 0}, {-1, 1}, // Top-left, Top, Top-right
            {0, -1},          {0, 1},   // Left,       Right
            {1, -1},  {1, 0}, {1, 1}    // Bottom-left, Bottom, Bottom-right
        };

        // Step 3: BFS setup
        // Queue stores {row, col, stepsSoFar}
        Queue<int[]> q = new LinkedList<>();
        boolean[][] visited = new boolean[n][n]; // To avoid revisiting cells

        // Start BFS from (0,0) with 1 step
        q.offer(new int[]{0, 0, 1});
        visited[0][0] = true;

        // Step 4: BFS loop
        while (!q.isEmpty()) {
            int[] curr = q.poll();
            int r = curr[0], c = curr[1], dist = curr[2];

            // If we reached the destination, return the steps taken
            if (r == n - 1 && c == n - 1) return dist;

            // Try all 8 directions
            for (int[] d : dirs) {
                int nr = r + d[0]; // New row
                int nc = c + d[1]; // New col

                // Check boundaries, open cell, and not visited before
                if (nr >= 0 && nr < n && nc >= 0 && nc < n &&
                    grid[nr][nc] == 0 && !visited[nr][nc]) {

                    visited[nr][nc] = true;       // Mark as visited
                    q.offer(new int[]{nr, nc, dist + 1}); // Add to queue with updated distance
                }
            }
        }

        // Step 5: If BFS finishes without reaching destination → no path exists
        return -1;
    }
}
```

### 💡 Approach 2: Easy Java Solution, using BFS — [`Solution1091_ShortestPathInBinaryMatrix_Approach2.java`](./Solution1091_ShortestPathInBinaryMatrix_Approach2.java)

#### 📝 Explanation

**Approach: BFS (Breadth-First Search)**

---

We use BFS to find the shortest path in an unweighted binary matrix from the top-left to the bottom-right corner, moving in all 8 directions.
Each visited cell is marked to avoid revisiting.

**Time Complexity: O(n²)**
Each cell is visited at most once in an n x n grid.

**Space Complexity: O(n²)**
Queue stores positions, and we mutate the grid to track visited cells.

---

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-binary-matrix/solutions/891250/)_

```java
import java.util.*;

public class Solution1091_ShortestPathInBinaryMatrix_Approach2 {
    // Custom class to store coordinates and path length
    class Cell {
        int row, col, steps;
        
        Cell(int row, int col, int steps) {
            this.row = row;
            this.col = col;
            this.steps = steps;
        }
    }
    
    public int shortestPathBinaryMatrix(int[][] grid) {
        return bfs(grid, 0, 0, grid.length - 1, grid[0].length - 1);
    }
    
    public int bfs(int[][] grid, int startRow, int startCol, int targetRow, int targetCol) {
        Queue<Cell> queue = new LinkedList<>();
        queue.add(new Cell(startRow, startCol, 1));
        
        while (!queue.isEmpty()) {
            Cell current = queue.remove();
            int r = current.row;
            int c = current.col;
            int steps = current.steps;
    
            // Check bounds and if cell is not blocked
            if (r >= 0 && c >= 0 && r < grid.length && c < grid[0].length && grid[r][c] != 1) {
                // Mark current cell as visited
                grid[r][c] = 1;
    
                // Target reached
                if (r == targetRow && c == targetCol)
                    return steps;
    
                // Move in 8 directions
                queue.add(new Cell(r - 1, c, steps + 1));
                queue.add(new Cell(r - 1, c + 1, steps + 1));
                queue.add(new Cell(r, c + 1, steps + 1));
                queue.add(new Cell(r + 1, c + 1, steps + 1));
                queue.add(new Cell(r + 1, c, steps + 1));
                queue.add(new Cell(r + 1, c - 1, steps + 1));
                queue.add(new Cell(r, c - 1, steps + 1));
                queue.add(new Cell(r - 1, c - 1, steps + 1));
            }
        }
    
        // No valid path exists
        return -1;
    }
}
```

### 💡 Approach 3: [Super Easy🔥] | 8-Directional BFS Explanation🚀 | Java, C++, Python, JavaScript — [`Solution1091_ShortestPathInBinaryMatrix_Approach3.java`](./Solution1091_ShortestPathInBinaryMatrix_Approach3.java)

#### 📝 Explanation

**🧠 Intuition**

The problem asks for the shortest path from the top-left cell to the bottom-right cell in a binary matrix. Since the edges between adjacent cells (including diagonals) all have an equal weight of 1, this is a **Shortest Path in an unweighted graph** problem. **Breadth-First Search (BFS)** is the optimal algorithm for this scenario. BFS explores all possible paths layer by layer—first visiting all cells at distance 2, then distance 3, and so on. This guarantees that the first time we reach the destination, the path taken is the shortest possible.

---

**🚀 Approach**

1. **Sanity Check:** If the starting cell `(0,0)` or the target cell `(n-1, n-1)` is blocked (contains a `1`), a path is impossible. Return -1 immediately.
2. **Initialize BFS:**
* Create a **Queue** and add the starting coordinate `(0,0)`.
* Maintain a `visited` 2D array (or modify the grid in-place) to avoid processing the same cell twice.
* Use a `dist` array or store the current path length within the queue elements.

3. **8-Directional Movement:** Unlike standard grid problems, this allows movement in **8 directions** (horizontal, vertical, and diagonal). Define a `directions` array to represent these offsets.
4. **Process Queue:**
* While the queue is not empty, poll the current cell.
* If the current cell is the bottom-right target, return the accumulated distance.
* Check all 8 neighbors. If a neighbor is within bounds, is a `0` (clear path), and hasn't been visited:
* Mark it as visited.
* Update its distance as `current_dist + 1`.
* Add it to the queue.

5. **Termination:** If the queue becomes empty and the target wasn't reached, return -1.

---

**📈 Complexity**

* **Time complexity:** *`O(n * n)`* — In the worst case, we visit every cell in the  matrix once.
* **Space complexity:** *`O(n * n)`* — To store the `visited` array and the BFS queue.

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-binary-matrix/solutions/7505103/)_

```java
import java.util.*;

public class Solution1091_ShortestPathInBinaryMatrix_Approach3 {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if (grid[0][0] == 1 || grid[n - 1][n - 1] == 1) return -1;

        // **8 directions** including diagonals
        int[][] directions = {
            {-1,-1}, {0,-1}, {1,-1},
            {-1,0},           {1,0},
            {-1,1},  {0,1},  {1,1}
        };

        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{0, 0, 1}); // {row, col, distance}
        
        boolean[][] visited = new boolean[n][n];
        visited[0][0] = true;

        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int r = curr[0], c = curr[1], d = curr[2];

            if (r == n - 1 && c == n - 1) return d;

            for (int[] dir : directions) {
                int nr = r + dir[0];
                int nc = c + dir[1];

                if (nr >= 0 && nr < n && nc >= 0 && nc < n && 
                    grid[nr][nc] == 0 && !visited[nr][nc]) {
                    visited[nr][nc] = true;
                    queue.offer(new int[]{nr, nc, d + 1});
                }
            }
        }
        return -1;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1091_ShortestPathInBinaryMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1091_shortest_path_in_binary_matrix/java/Solution1091_ShortestPathInBinaryMatrix_Approach1Test.java)
- [`Solution1091_ShortestPathInBinaryMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1091_shortest_path_in_binary_matrix/java/Solution1091_ShortestPathInBinaryMatrix_Approach2Test.java)
- [`Solution1091_ShortestPathInBinaryMatrix_Approach3Test.java`](../../../../../../test/java/leetcode/matrix/lc_1091_shortest_path_in_binary_matrix/java/Solution1091_ShortestPathInBinaryMatrix_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
