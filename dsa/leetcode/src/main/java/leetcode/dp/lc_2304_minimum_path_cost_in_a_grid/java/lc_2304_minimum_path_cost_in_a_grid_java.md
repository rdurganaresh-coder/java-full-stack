<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2304 — Minimum Path Cost in a Grid

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2304** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution2304_MinimumPathCostInAGrid.java`](./Solution2304_MinimumPathCostInAGrid.java) | [Open Problem](https://leetcode.com/problems/minimum-path-cost-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `m x n` integer matrix `grid` consisting of **distinct** integers from `0` to `m * n - 1`. You can move in this matrix from a cell to any other cell in the **next** row. That is, if you are in cell `(x, y)` such that `x < m - 1`, you can move to any of the cells `(x + 1, 0)`, `(x + 1, 1)`, ..., `(x + 1, n - 1)`. **Note** that it is not possible to move from cells in the last row.

Each possible move has a cost given by a **0-indexed** 2D array `moveCost` of size `(m * n) x n`, where `moveCost[i][j]` is the cost of moving from a cell with value `i` to a cell in column `j` of the next row. The cost of moving from cells in the last row of `grid` can be ignored.

The cost of a path in `grid` is the **sum** of all values of cells visited plus the **sum** of costs of all the moves made. Return _the**minimum** cost of a path that starts from any cell in the **first** row and ends at any cell in the **last** row._

**Example 1:**

![](./images/lc_2304_minimum_path_cost_in_a_grid_img1.png)
    
    
    **Input:** grid = [[5,3],[4,0],[2,1]], moveCost = [[9,8],[1,5],[10,12],[18,6],[2,4],[14,3]]
    **Output:** 17
    **Explanation:** The path with the minimum possible cost is the path 5 -> 0 -> 1.
    - The sum of the values of cells visited is 5 + 0 + 1 = 6.
    - The cost of moving from 5 to 0 is 3.
    - The cost of moving from 0 to 1 is 8.
    So the total cost of the path is 6 + 3 + 8 = 17.
    

**Example 2:**
    
    
    **Input:** grid = [[5,1,2],[4,0,3]], moveCost = [[12,10,15],[20,23,8],[21,7,1],[8,1,13],[9,10,25],[5,3,2]]
    **Output:** 6
    **Explanation:** The path with the minimum possible cost is the path 2 -> 3.
    - The sum of the values of cells visited is 2 + 3 = 5.
    - The cost of moving from 2 to 3 is 1.
    So the total cost of this path is 5 + 1 = 6.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `2 <= m, n <= 50`
  * `grid` consists of distinct integers from `0` to `m * n - 1`.
  * `moveCost.length == m * n`
  * `moveCost[i].length == n`
  * `1 <= moveCost[i][j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 🚀 Easy Explanation + Intuition + Diagram 📊 | DP 💾 — [`Solution2304_MinimumPathCostInAGrid.java`](./Solution2304_MinimumPathCostInAGrid.java)

#### 📝 Explanation

**🎮 Problem Story (Easy Version)**

*Read it slowly, line by line — you’ll get a clear, deep understanding. Trust me 😉*

You’re stuck in a grid city 🏙️.

- Every cell has a **cost to step on** (like a toll gate 🚧).
- Moving to the next row also has a **portal fee** (given by `moveCost`) 🚪💸.

Your job:
- Start from **any cell in the first row**
- Move down row by row
- Pay the **cell cost + move cost** each time
- Reach the bottom with the **least total cost** — without selling your kidneys 😅

or
🎯 Goal   -> *Find the minimum total cost path from top to bottom.*

---

**🤔 Intuition ( Why DP? )**

At each cell `(r,c)`, you can move to any cell in the next row with a cost.
***Multiple paths overlap by reaching the same future cells → classic overlapping subproblems.***

The cost from `(r,c)` depends on the minimum cost from the next row's possible moves (**optimal substructure**).

Brute-force would be exponential.
DP lets us cache and reuse results for each `(r,c)`, cutting time to `O(m × n²)`.

***GOLDEN Rule:💛***
*If a problem has choices, overlapping subproblems,
and you need min/max/sum over paths — it screams DP.*

---

**📊 DP State**

`f(r, c)` = minimum cost from cell `(r, c)` to the bottom.

- From `(r, c)`, you can jump to any `(r+1, i)`, pay `moveCost[nums[r][c]][i]`, and move.
- Base Case: At the last row? Just pay the cell value and chill.

---

**Diagram to Understand Better**

Edit : For every `(row, col) `you need call n (no of columns) times

**📈 Time & Space Complexity**

- **Time:** `O(m × n²)` → for each cell, try n moves for m rows.
- **Space:** `O(m × n)` → for the DP table.

---

**🧠 Memoization Code (Top-Down)**

----------

**📉 Tabulation Code (Bottom-Up)**

----------

**Thank you, I hope i was able to make you understand**

_Explanation source: [original post](https://leetcode.com/problems/minimum-path-cost-in-a-grid/solutions/6838262/)_

```java
import java.util.*;

public class Solution2304_MinimumPathCostInAGrid {
    int[][] nums, moves;
    Integer[][] dp;

    public int minPathCost(int[][] grid, int[][] moveCost) {
        nums = grid;
        moves = moveCost;
        dp = new Integer[nums.length][nums[0].length];
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i < nums[0].length; i++) {
            ans = Math.min(ans, f(0, i));
        }
        return ans;
    }

    int f(int r, int c) {
        if (r == nums.length - 1) return nums[r][c];
        if (dp[r][c] != null) return dp[r][c];

        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums[0].length; i++) {
            int move = moves[nums[r][c]][i];
            min = Math.min(min, move + f(r + 1, i));
        }
        return dp[r][c] = nums[r][c] + min;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2304_MinimumPathCostInAGridTest.java`](../../../../../../test/java/leetcode/dp/lc_2304_minimum_path_cost_in_a_grid/java/Solution2304_MinimumPathCostInAGridTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
