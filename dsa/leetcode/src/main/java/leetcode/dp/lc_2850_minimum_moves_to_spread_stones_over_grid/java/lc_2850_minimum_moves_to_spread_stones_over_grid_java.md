<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2850 — Minimum Moves to Spread Stones Over Grid

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Bit Manipulation, Matrix, Bitmask*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2850** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Bit Manipulation, Matrix, Bitmask | [`Solution2850_MinimumMovesToSpreadStonesOverGrid.java`](./Solution2850_MinimumMovesToSpreadStonesOverGrid.java) | [Open Problem](https://leetcode.com/problems/minimum-moves-to-spread-stones-over-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** 2D integer matrix `grid` of size `3 * 3`, representing the number of stones in each cell. The grid contains exactly `9` stones, and there can be **multiple** stones in a single cell.

In one move, you can move a single stone from its current cell to any other cell if the two cells share a side.

Return _the**minimum number of moves** required to place one stone in each cell_.

**Example 1:**

![](./images/lc_2850_minimum_moves_to_spread_stones_over_grid_img1.svg)
    
    
    **Input:** grid = [[1,1,0],[1,1,1],[1,2,1]]
    **Output:** 3
    **Explanation:** One possible sequence of moves to place one stone in each cell is: 
    1- Move one stone from cell (2,1) to cell (2,2).
    2- Move one stone from cell (2,2) to cell (1,2).
    3- Move one stone from cell (1,2) to cell (0,2).
    In total, it takes 3 moves to place one stone in each cell of the grid.
    It can be shown that 3 is the minimum number of moves required to place one stone in each cell.
    

**Example 2:**

![](./images/lc_2850_minimum_moves_to_spread_stones_over_grid_img2.svg)
    
    
    **Input:** grid = [[1,3,0],[1,0,0],[1,0,3]]
    **Output:** 4
    **Explanation:** One possible sequence of moves to place one stone in each cell is:
    1- Move one stone from cell (0,1) to cell (0,2).
    2- Move one stone from cell (0,1) to cell (1,1).
    3- Move one stone from cell (2,2) to cell (1,2).
    4- Move one stone from cell (2,2) to cell (2,1).
    In total, it takes 4 moves to place one stone in each cell of the grid.
    It can be shown that 4 is the minimum number of moves required to place one stone in each cell.
    

**Constraints:**

  * `grid.length == grid[i].length == 3`
  * `0 <= grid[i][j] <= 9`
  * Sum of `grid` is equal to `9`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2850_MinimumMovesToSpreadStonesOverGrid.java`](./Solution2850_MinimumMovesToSpreadStonesOverGrid.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

****
**Approach**

****

**Complexity**

**- Time complexity:**
****

**Therefore, the overall time complexity is O(8^(n\xB2)).**

**- Space complexity:**
****

**Code (C++)**

**Code (Java)**

_Explanation source: [original post](https://leetcode.com/problems/minimum-moves-to-spread-stones-over-grid/solutions/4024629/)_

```java
import java.util.*;

public class Solution2850_MinimumMovesToSpreadStonesOverGrid {
    public int minimumMoves(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2850_MinimumMovesToSpreadStonesOverGridTest.java`](../../../../../../test/java/leetcode/dp/lc_2850_minimum_moves_to_spread_stones_over_grid/java/Solution2850_MinimumMovesToSpreadStonesOverGridTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
