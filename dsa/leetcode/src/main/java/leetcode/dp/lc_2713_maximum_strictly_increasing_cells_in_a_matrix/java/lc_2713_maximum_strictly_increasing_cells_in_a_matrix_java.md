<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2713 — Maximum Strictly Increasing Cells in a Matrix

### *Dynamic Programming · Array, Hash Table, Binary Search, Dynamic Programming, Memoization, Sorting, Matrix, Ordered Set*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2713** | 🔴 Hard | Array, Hash Table, Binary Search, Dynamic Programming, Memoization, Sorting, Matrix, Ordered Set | [`Solution2713_MaximumStrictlyIncreasingCellsInAMatrix.java`](./Solution2713_MaximumStrictlyIncreasingCellsInAMatrix.java) | [Open Problem](https://leetcode.com/problems/maximum-strictly-increasing-cells-in-a-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **1-indexed** `m x n` integer matrix `mat`, you can select any cell in the matrix as your **starting cell**.

From the starting cell, you can move to any other cell **in the** **same row or column** , but only if the value of the destination cell is **strictly greater** than the value of the current cell. You can repeat this process as many times as possible, moving from cell to cell until you can no longer make any moves.

Your task is to find the **maximum number of cells** that you can visit in the matrix by starting from some cell.

Return _an integer denoting the maximum number of cells that can be visited._

**Example 1:**

**![](./images/lc_2713_maximum_strictly_increasing_cells_in_a_matrix_img1.png)**
    
    
    **Input:** mat = [[3,1],[3,4]]
    **Output:** 2
    **Explanation:** The image shows how we can visit 2 cells starting from row 1, column 2. It can be shown that we cannot visit more than 2 cells no matter where we start from, so the answer is 2. 
    

**Example 2:**

**![](./images/lc_2713_maximum_strictly_increasing_cells_in_a_matrix_img2.png)**
    
    
    **Input:** mat = [[1,1],[1,1]]
    **Output:** 1
    **Explanation:** Since the cells must be strictly increasing, we can only visit one cell in this example. 
    

**Example 3:**

**![](./images/lc_2713_maximum_strictly_increasing_cells_in_a_matrix_img3.png)**
    
    
    **Input:** mat = [[3,1,6],[-9,5,7]]
    **Output:** 4
    **Explanation:** The image above shows how we can visit 4 cells starting from row 2, column 1. It can be shown that we cannot visit more than 4 cells no matter where we start from, so the answer is 4. 
    

**Constraints:**

  * `m == mat.length `
  * `n == mat[i].length `
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `-10^5 <= mat[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2713_MaximumStrictlyIncreasingCellsInAMatrix.java`](./Solution2713_MaximumStrictlyIncreasingCellsInAMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Apply `dp` solution,
`dp[i][j]` means the maximum steps can go from the first cell.
Initial all `dp[i][j] = 0` at first,
and the smallest cell `A[i][j]` will start with `dp[i][j] = 1`.
<br>

**Explanation**

Sort pairs `[i, j]` by value of `M[i][j]`,
and then iterate cells in increasing order.

For each `M[i][j]`,
find out the current maximum steps in the same row and col,
`dp[i][j] = max(max steps in row, max steps in col) + 1`.

To make this process efficient,
we use `res[i]` to record the maximum step for row `i`,
we use `res[m + j]` to record the maximum step for col `j`.

Repeat this process until we find the steps for all cells,
return the maximum one.
<br>

**Complexity**

Time `O(mnlogmn)`
Space `O(mn)`
<br>

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/maximum-strictly-increasing-cells-in-a-matrix/solutions/3570296/)_

```java
import java.util.*;

public class Solution2713_MaximumStrictlyIncreasingCellsInAMatrix {
    public int maxIncreasingCells(int[][] mat) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2713_MaximumStrictlyIncreasingCellsInAMatrixTest.java`](../../../../../../test/java/leetcode/dp/lc_2713_maximum_strictly_increasing_cells_in_a_matrix/java/Solution2713_MaximumStrictlyIncreasingCellsInAMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
