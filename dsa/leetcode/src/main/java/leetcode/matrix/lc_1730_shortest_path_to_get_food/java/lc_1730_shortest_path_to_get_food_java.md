<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1730 — Shortest Path to Get Food

### *Matrices & Grids · Array, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1730** | 🟡 Medium | Array, Breadth-First Search, Matrix | [`Solution1730_ShortestPathToGetFood_Approach1.java`](./Solution1730_ShortestPathToGetFood_Approach1.java) · [`Solution1730_ShortestPathToGetFood_Approach2.java`](./Solution1730_ShortestPathToGetFood_Approach2.java) | [Open Problem](https://leetcode.com/problems/shortest-path-to-get-food/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

> 🔒 _Full problem description requires LeetCode Premium or can be viewed directly on [LeetCode](https://leetcode.com/problems/shortest-path-to-get-food/)._

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1730_ShortestPathToGetFood_Approach1.java`](./Solution1730_ShortestPathToGetFood_Approach1.java)

```java
import java.util.*;

public class Solution1730_ShortestPathToGetFood_Approach1 {

    // Possible moves: right, left, up, down
    private final int[][] dir = { { 0, 1 }, { 0, -1 }, { -1, 0 }, { 1, 0 } };

    public int getFood(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;

        // Find starting position marked as '*'
        int[] start = { -1, -1 };
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == '*') {
                    start[0] = i;
                    start[1] = j;
                    break;
                }
            }
        }

        // BFS queue for level-by-level traversal
        Queue<int[]> queue = new LinkedList<>();
        queue.add(start);
        int steps = 1;

        // BFS traversal
        while (!queue.isEmpty()) {
            int levelSize = queue.size();

            // Process all cells at current level
            while (levelSize-- > 0) {
                int[] pos = queue.poll();

                // Try all four directions
                for (int[] d : dir) {
                    int newRow = d[0] + pos[0];
                    int newCol = d[1] + pos[1];

                    if (isValid(grid, newRow, newCol)) {
                        // Found food
                        if (grid[newRow][newCol] == '#') return steps;

                        // Mark as visited and add to queue
                        grid[newRow][newCol] = 'X';
                        queue.add(new int[] { newRow, newCol });
                    }
                }
            }
            steps++;
        }

        // No path found to food
        return -1;
    }

    // Check if position is within bounds and not blocked
    private boolean isValid(char[][] grid, int row, int col) {
        return (
            row >= 0 &&
            col >= 0 &&
            row < grid.length &&
            col < grid[0].length &&
            grid[row][col] != 'X'
        );
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1730_ShortestPathToGetFood_Approach2.java`](./Solution1730_ShortestPathToGetFood_Approach2.java)

```java
import java.util.*;

public class Solution1730_ShortestPathToGetFood_Approach2 {

    // Direction vectors for up, down, left, right movement
    private final int[][] dirs = { { 0, 1 }, { 0, -1 }, { -1, 0 }, { 1, 0 } };

    public int getFood(char[][] grid) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[] start = { -1, -1 };
        List<int[]> foods = new ArrayList<>();

        // Find starting position and all food locations
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                if (grid[r][c] == '*') {
                    start = new int[] { r, c };
                } else if (grid[r][c] == '#') {
                    foods.add(new int[] { r, c });
                }
            }
        }

        if (foods.isEmpty()) {
            return -1;
        }

        // Track visited cells to avoid cycles
        boolean[][] seen = new boolean[rows][cols];

        // Priority queue stores: [estimated total cost, steps taken, row, col]
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);

        // Calculate initial Manhattan distance estimate to nearest food
        int initCost = calcDist(start[0], start[1], foods);
        pq.add(new int[] { initCost, 0, start[0], start[1] });

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int estCost = curr[0];
            int steps = curr[1];
            int r = curr[2];
            int c = curr[3];

            // Try all four directions
            for (int[] d : dirs) {
                int newR = r + d[0];
                int newC = c + d[1];

                if (!isValid(grid, newR, newC) || seen[newR][newC]) {
                    continue;
                }

                // If food found, return total steps taken
                if (grid[newR][newC] == '#') {
                    return steps + 1;
                } else {
                    seen[newR][newC] = true;
                    // Calculate new Manhattan distance estimate
                    int newEst = calcDist(newR, newC, foods);
                    pq.add(
                        new int[] { newEst + steps + 1, steps + 1, newR, newC }
                    );
                }
            }
        }

        return -1;
    }

    // Calculate Manhattan distance to nearest food
    private int calcDist(int r, int c, List<int[]> foods) {
        int minDist = Integer.MAX_VALUE;
        for (int[] food : foods) {
            int dist = Math.abs(food[0] - r) + Math.abs(food[1] - c);
            minDist = Math.min(minDist, dist);
        }
        return minDist;
    }

    // Check if position is within grid bounds and not an obstacle
    private boolean isValid(char[][] grid, int r, int c) {
        return (
            r >= 0 &&
            c >= 0 &&
            r < grid.length &&
            c < grid[0].length &&
            grid[r][c] != 'X'
        );
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1730_ShortestPathToGetFood_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1730_shortest_path_to_get_food/java/Solution1730_ShortestPathToGetFood_Approach1Test.java)
- [`Solution1730_ShortestPathToGetFood_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1730_shortest_path_to_get_food/java/Solution1730_ShortestPathToGetFood_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
