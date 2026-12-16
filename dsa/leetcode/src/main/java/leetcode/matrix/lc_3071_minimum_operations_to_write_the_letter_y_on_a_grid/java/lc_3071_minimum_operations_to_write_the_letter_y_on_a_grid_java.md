<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3071 — Minimum Operations to Write the Letter Y on a Grid

### *Matrices & Grids · Array, Hash Table, Matrix, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3071** | 🟡 Medium | Array, Hash Table, Matrix, Counting | [`Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid.java`](./Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid.java) | [Open Problem](https://leetcode.com/problems/minimum-operations-to-write-the-letter-y-on-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `n x n` grid where `n` is odd, and `grid[r][c]` is `0`, `1`, or `2`.

We say that a cell belongs to the Letter **Y** if it belongs to one of the following:

  * The diagonal starting at the top-left cell and ending at the center cell of the grid.
  * The diagonal starting at the top-right cell and ending at the center cell of the grid.
  * The vertical line starting at the center cell and ending at the bottom border of the grid.



The Letter **Y** is written on the grid if and only if:

  * All values at cells belonging to the Y are equal.
  * All values at cells not belonging to the Y are equal.
  * The values at cells belonging to the Y are different from the values at cells not belonging to the Y.



Return _the**minimum** number of operations needed to write the letter Y on the grid given that in one operation you can change the value at any cell to_ `0` _,_ `1` _,_ _or_ `2` _._

**Example 1:**

![](./images/lc_3071_minimum_operations_to_write_the_letter_y_on_a_grid_img1.png)
    
    
    **Input:** grid = [[1,2,2],[1,1,0],[0,1,0]]
    **Output:** 3
    **Explanation:** We can write Y on the grid by applying the changes highlighted in blue in the image above. After the operations, all cells that belong to Y, denoted in bold, have the same value of 1 while those that do not belong to Y are equal to 0.
    It can be shown that 3 is the minimum number of operations needed to write Y on the grid.
    

**Example 2:**

![](./images/lc_3071_minimum_operations_to_write_the_letter_y_on_a_grid_img2.png)
    
    
    **Input:** grid = [[0,1,0,1,0],[2,1,0,1,2],[2,2,2,0,1],[2,2,2,2,2],[2,1,2,2,2]]
    **Output:** 12
    **Explanation:** We can write Y on the grid by applying the changes highlighted in blue in the image above. After the operations, all cells that belong to Y, denoted in bold, have the same value of 0 while those that do not belong to Y are equal to 2. 
    It can be shown that 12 is the minimum number of operations needed to write Y on the grid.

**Constraints:**

  * `3 <= n <= 49 `
  * `n == grid.length == grid[i].length`
  * `0 <= grid[i][j] <= 2`
  * `n` is odd.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid.java`](./Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

<!-- Describe your approach to solving the problem. -->
- Write a function to check the operations for a particular value y and a value of not y cell.
- Then check the operation count for all the 6 combinations (0,1), (1,0), (1,2), (2,1), (0,2), (2,0) using above function and take the min as the answer
- To check if the cell is belong to Y or not here are the 3 cases we need to check for :
    - To check for left side diagonal of Y, check if both row & col are equal or not and the row is belong to upper half of the grid => (i <= n/2 && i == j )
    - To check for the right side diagonal of Y, check if the sum of row + col is equal to grid.size()-1 and it must be on upper half of the rows => (i <= n/2 && i + j == n - 1)
    - To check the vertical line of the Y we need to check if the row is in lower half and col is equal to half of the total col size => (i > n/2 && j == n/2)

**Complexity**

- Time complexity: O(N.N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**C++**

**Java**

---

<b> Here is an article of my last interview experience - A Journey to FAANG Company, I recomand you to go through this to know which all resources I have used & how I cracked interview at Amazon:
https://leetcode.com/discuss/interview-experience/3171859/Journey-to-a-FAANG-Company-Amazon-or-SDE2-(L5)-or-Bangalore-or-Oct-2022-Accepted

---

_Explanation source: [original post](https://leetcode.com/problems/minimum-operations-to-write-the-letter-y-on-a-grid/solutions/4813809/)_

```java
import java.util.*;

public class Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid {
    public int minimumOperationsToWriteY(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3071_MinimumOperationsToWriteTheLetterYOnAGridTest.java`](../../../../../../test/java/leetcode/matrix/lc_3071_minimum_operations_to_write_the_letter_y_on_a_grid/java/Solution3071_MinimumOperationsToWriteTheLetterYOnAGridTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
