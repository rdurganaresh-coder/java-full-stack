<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #463 — Island Perimeter

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#463** | 🟢 Easy | Array, Depth-First Search, Breadth-First Search, Matrix | [`Solution0463_IslandPerimeter.java`](./Solution0463_IslandPerimeter.java) | [Open Problem](https://leetcode.com/problems/island-perimeter/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given `row x col` `grid` representing a map where `grid[i][j] = 1` represents land and `grid[i][j] = 0` represents water.

Grid cells are connected **horizontally/vertically** (not diagonally). The `grid` is completely surrounded by water, and there is exactly one island (i.e., one or more connected land cells).

The island doesn't have "lakes", meaning the water inside isn't connected to the water around the island. One cell is a square with side length 1. The grid is rectangular, width and height don't exceed 100. Determine the perimeter of the island.

**Example 1:**

![](./images/lc_0463_island_perimeter_img1.png)
    
    
    **Input:** grid = [[0,1,0,0],[1,1,1,0],[0,1,0,0],[1,1,0,0]]
    **Output:** 16
    **Explanation:** The perimeter is the 16 yellow stripes in the image above.
    

**Example 2:**
    
    
    **Input:** grid = [[1]]
    **Output:** 4
    

**Example 3:**
    
    
    **Input:** grid = [[1,0]]
    **Output:** 4
    

**Constraints:**

  * `row == grid.length`
  * `col == grid[i].length`
  * `1 <= row, col <= 100`
  * `grid[i][j]` is `0` or `1`.
  * There is exactly one island in `grid`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0463_IslandPerimeter.java`](./Solution0463_IslandPerimeter.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**\uD83D\uDE80 Hi, I\'m [Mohammed Raziullah Ansari](https://leetcode.com/Mohammed_Raziullah_Ansari/), and I\'m excited to share 2 ways to solve this question with detailed explanation of each approach**

**Problem Explaination\uD83C\uDFAF**

The `Island Perimeter` problem involves calculating the perimeter of an island represented by a 2D grid where `1` denotes land and `0` denotes water. Each cell of land contributes to the perimeter based on its surrounding neighboring cells.

**\uD83D\uDD0D Methods To Solve This Problem**

I\'ll be covering two different methods to solve this problem:
1.  Iterative Approach with Counting Borders
2. Depth-First Search (DFS)

**1\uFE0F\u20E3 Iterative Approach with Counting Borders**

In this method, we iterate through each cell of the grid. For every cell that represents land (denoted by `1`), we initially assume it contributes 4 units to the perimeter. Then, we adjust this count based on the neighboring cells.

- For each land cell (`grid[r][c] == 1`), add 4 to the perimeter count since the cell has four potential sides.
- Check the left neighbor (`grid[r][c-1]`) and the top neighbor (`grid[r-1][c]`). If either of these neighbors is also land (`1`), it means the shared side between the current cell and its neighbor is internal to the island and should not contribute to the perimeter. Therefore, we subtract 2 from the perimeter count for each such shared side.

By iterating over all cells and adjusting the perimeter count accordingly, we can efficiently compute the total perimeter of the entire island.

<!-- # Complexity
- \u23F1\uFE0F Time Complexity: `O(n)` where n is the number of pairs in the list.
 -->
<!-- - \uD83D\uDE80 Space Complexity: `O(n)` for the HashSet. -->

**Code\uD83D\uDC68\uD83C\uDFFB\u200D\uD83D\uDCBB**

**2\uFE0F\u20E3 Depth-First Search (DFS)**

This method utilizes Depth-First Search (DFS) to traverse and count the perimeter of the island. We define a helper function `dfs(r, c)` that recursively explores all adjacent cells of a given cell `(r, c)`.

- If a cell is out of the grid bounds or is water (`0`), it contributes 1 to the perimeter (since water cells have an exposed border).
- If a cell is land (`1`), we mark it as visited by changing its value to `-1` to avoid recounting, then recursively explore its four neighboring cells (up, down, left, right).
- The base case for the recursion is when the cell is out of bounds or is water, which contributes 1 to the perimeter.

By iterating through each cell of the grid and invoking the `dfs` function on unvisited land cells, we can compute the total perimeter of the island.
<!-- # Complexity
- \u23F1\uFE0F Time Complexity: `O(n)` where n is the number of pairs in the list.

- \uD83D\uDE80 Space Complexity: `O(n)` for the two lists. -->

**Code\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB**

**\uD83D\uDCA1 I invite you to check out [my profile](https://leetcode.com/Mohammed_Raziullah_Ansari/) for detailed explanations and code for each method. Happy coding and learning! \uD83D\uDCDA**

_Explanation source: [original post](https://leetcode.com/problems/island-perimeter/solutions/5039036/)_

```java
import java.util.*;

public class Solution0463_IslandPerimeter {
    public int islandPerimeter(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0463_IslandPerimeterTest.java`](../../../../../../test/java/leetcode/matrix/lc_0463_island_perimeter/java/Solution0463_IslandPerimeterTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
