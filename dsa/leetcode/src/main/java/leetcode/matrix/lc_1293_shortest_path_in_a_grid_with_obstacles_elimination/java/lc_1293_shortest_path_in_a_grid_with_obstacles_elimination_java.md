<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1293 — Shortest Path in a Grid with Obstacles Elimination

### *Matrices & Grids · Array, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1293** | 🔴 Hard | Array, Breadth-First Search, Matrix | [`Solution1293_ShortestPathInAGridWithObstaclesElimination.java`](./Solution1293_ShortestPathInAGridWithObstaclesElimination.java) | [Open Problem](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid` where each cell is either `0` (empty) or `1` (obstacle). You can move up, down, left, or right from and to an empty cell in **one step**.

Return _the minimum number of**steps** to walk from the upper left corner _`(0, 0)`_to the lower right corner_`(m - 1, n - 1)`_given that you can eliminate**at most** _`k` _obstacles_. If it is not possible to find such walk return `-1`.

**Example 1:**

![](./images/lc_1293_shortest_path_in_a_grid_with_obstacles_elimination_img1.jpg)
    
    
    **Input:** grid = [[0,0,0],[1,1,0],[0,0,0],[0,1,1],[0,0,0]], k = 1
    **Output:** 6
    **Explanation:** 
    The shortest path without eliminating any obstacle is 10.
    The shortest path with one obstacle elimination at position (3,2) is 6. Such path is (0,0) -> (0,1) -> (0,2) -> (1,2) -> (2,2) -> **(3,2)** -> (4,2).
    

**Example 2:**

![](./images/lc_1293_shortest_path_in_a_grid_with_obstacles_elimination_img2.jpg)
    
    
    **Input:** grid = [[0,1,1],[1,1,1],[1,0,0]], k = 1
    **Output:** -1
    **Explanation:** We need to eliminate at least two obstacles to find such a walk.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 40`
  * `1 <= k <= m * n`
  * `grid[i][j]` is either `0` **or** `1`.
  * `grid[0][0] == grid[m - 1][n - 1] == 0`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1293_ShortestPathInAGridWithObstaclesElimination.java`](./Solution1293_ShortestPathInAGridWithObstaclesElimination.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

This most optimal BFS Solution is actually not as straightforward as it seems to be. The **visited** matrix record the minimum obstacles removed to get to that entry. Thus, this Solution is different from the classic BFS Algorithm in these aspects :
1. a position (x,y) may be visited more than 1 time
2. a position (newX, newY) should not enter queue if we have a more optimal result

Namely, we have the following code:

instead of

And in during the BFS process, we have:

instead of

The solution below is a direct analogy to the classical BFS Algorithm:

However, I still want to point out that the reasoning above is really similar to Dijkstra\'s Algorithm. This Dijkstra-Solution is actually even more straightforward.

Before jump into the Dijkstra-Solution, I recommand comparing these problems:
*  [1102. Path With Maximum Minimum Value](https://leetcode.com/problems/path-with-maximum-minimum-value/discuss/1168839/Java-clean-Dijkstra-Solution-with-O(mn-log(mn))-Time-oror-with-comments)
*  [1368. Minimum Cost to Make at Least One Valid Path in a Grid](https://leetcode.com/problems/minimum-cost-to-make-at-least-one-valid-path-in-a-grid/discuss/1168854/Java-clean-Dijkstra-Solution-with-O(mn-log(mn))-Time-oror-with-comments)
*  [1631. Path With Minimum Effort](https://leetcode.com/problems/path-with-minimum-effort/discuss/1168825/Java-clean-Dijkstra-Solution-with-O(mn-*-log(mn))-Time-oror-with-comments)
*  [1293. Shortest Path in a Grid with Obstacles Elimination](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/discuss/1188835/Java-Clean-O(MNK-log(MNK))-Time-Dijkstra\'s-BFS-Solution-oror-with-comments)

_Explanation source: [original post](https://leetcode.com/problems/shortest-path-in-a-grid-with-obstacles-elimination/solutions/1188835/)_

```java
import java.util.*;

public class Solution1293_ShortestPathInAGridWithObstaclesElimination {
    public int shortestPath(int[][] grid, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1293_ShortestPathInAGridWithObstaclesEliminationTest.java`](../../../../../../test/java/leetcode/matrix/lc_1293_shortest_path_in_a_grid_with_obstacles_elimination/java/Solution1293_ShortestPathInAGridWithObstaclesEliminationTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
