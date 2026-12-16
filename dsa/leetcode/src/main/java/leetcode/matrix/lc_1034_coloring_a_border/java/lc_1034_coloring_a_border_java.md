<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1034 — Coloring A Border

### *Matrices & Grids · Array, Depth-First Search, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1034** | 🟡 Medium | Array, Depth-First Search, Breadth-First Search, Matrix | [`Solution1034_ColoringABorder.java`](./Solution1034_ColoringABorder.java) | [Open Problem](https://leetcode.com/problems/coloring-a-border/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid`, and three integers `row`, `col`, and `color`. Each value in the grid represents the color of the grid square at that location.

Two squares are called **adjacent** if they are next to each other in any of the 4 directions.

Two squares belong to the same **connected component** if they have the same color and they are adjacent.

The **border of a connected component** is all the squares in the connected component that are either adjacent to (at least) a square not in the component, or on the boundary of the grid (the first or last row or column).

You should color the **border** of the **connected component** that contains the square `grid[row][col]` with `color`.

Return _the final grid_.

**Example 1:**
    
    
    **Input:** grid = [[1,1],[1,2]], row = 0, col = 0, color = 3
    **Output:** [[3,3],[3,2]]
    

**Example 2:**
    
    
    **Input:** grid = [[1,2,2],[2,3,2]], row = 0, col = 1, color = 3
    **Output:** [[1,3,3],[2,3,3]]
    

**Example 3:**
    
    
    **Input:** grid = [[1,1,1],[1,1,1],[1,1,1]], row = 1, col = 1, color = 2
    **Output:** [[2,2,2],[2,1,2],[2,2,2]]
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 50`
  * `1 <= grid[i][j], color <= 1000`
  * `0 <= row < m`
  * `0 <= col < n`

---

## ☕ Java Solutions

### 💡 Approach 1: solve this !! — [`Solution1034_ColoringABorder.java`](./Solution1034_ColoringABorder.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/coloring-a-border/solutions/7556898/)_

```java
import java.util.*;

public class Solution1034_ColoringABorder 
{
    int m, n;
    int originalColor;
    boolean[][] visited;
    boolean[][] isBorder;
    int[][] directions = {{1,0},{-1,0},{0,1},{0,-1}};

    public int[][] colorBorder(int[][] grid, int row, int col, int color) 
    {
        m = grid.length;
        n = grid[0].length;
        originalColor = grid[row][col];
        visited = new boolean[m][n];
        isBorder = new boolean[m][n];
        dfs(grid, row, col);
        for (int i = 0; i < m; i++)
         {
            for (int j = 0; j < n; j++) 
            {
                if (isBorder[i][j]) 
                {
                    grid[i][j] = color;
                }
            }
        }
        return grid;
    }
    public void dfs(int[][] grid, int r, int c) 
    {
        visited[r][c] = true;
        boolean border = false;
        for (int[] d : directions) 
        {
            int nr = r + d[0];
            int nc = c + d[1];
            if (nr < 0 || nc < 0 || nr >= m || nc >= n) 
            {
                border = true;
            } 
            else if (grid[nr][nc] != originalColor)
            {
                border = true;
            } 
            else if (!visited[nr][nc]) 
            {
                dfs(grid, nr, nc);
            }
        }
        if (border)
        {
            isBorder[r][c] = true;
        }
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1034_ColoringABorderTest.java`](../../../../../../test/java/leetcode/matrix/lc_1034_coloring_a_border/java/Solution1034_ColoringABorderTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
