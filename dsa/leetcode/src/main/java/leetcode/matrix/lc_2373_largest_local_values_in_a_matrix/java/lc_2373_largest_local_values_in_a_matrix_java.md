<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2373 — Largest Local Values in a Matrix

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2373** | 🟢 Easy | Array, Matrix | [`Solution2373_LargestLocalValuesInAMatrix.java`](./Solution2373_LargestLocalValuesInAMatrix.java) | [Open Problem](https://leetcode.com/problems/largest-local-values-in-a-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` integer matrix `grid`.

Generate an integer matrix `maxLocal` of size `(n - 2) x (n - 2)` such that:

  * `maxLocal[i][j]` is equal to the **largest** value of the `3 x 3` matrix in `grid` centered around row `i + 1` and column `j + 1`.



In other words, we want to find the largest value in every contiguous `3 x 3` matrix in `grid`.

Return _the generated matrix_.

**Example 1:**

![](./images/lc_2373_largest_local_values_in_a_matrix_img1.png)
    
    
    **Input:** grid = [[9,9,8,1],[5,6,2,6],[8,2,6,4],[6,2,2,2]]
    **Output:** [[9,9],[8,6]]
    **Explanation:** The diagram above shows the original matrix and the generated matrix.
    Notice that each value in the generated matrix corresponds to the largest value of a contiguous 3 x 3 matrix in grid.

**Example 2:**

![](./images/lc_2373_largest_local_values_in_a_matrix_img2.png)
    
    
    **Input:** grid = [[1,1,1,1,1],[1,1,1,1,1],[1,1,2,1,1],[1,1,1,1,1],[1,1,1,1,1]]
    **Output:** [[2,2,2],[2,2,2],[2,2,2]]
    **Explanation:** Notice that the 2 is contained within every contiguous 3 x 3 matrix in grid.
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `3 <= n <= 100`
  * `1 <= grid[i][j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2373_LargestLocalValuesInAMatrix.java`](./Solution2373_LargestLocalValuesInAMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach: Sliding Window**

   - Loop through each cell of the input grid except for the border cells.

   - For each cell (non - border region), scan the 3x3 subgrid centered around it and find the maximum value.

   - Store the maximum values in a result grid of size (n - 2) x (m - 2), excluding border cells at indices `(i - 1, j - 1)` which is a shift by 1 to match  the problem\'s requiremnt that `res[i][j]`should correspond to the largest value of 3x3 matrix in the `gird` matrix centred around row `i + 1` and col `j + 1`.

   - Return the result grid containing the largest value of each contiguous 3x3 subgrid in the input grid.

This approach efficiently identifies the largest value within each 3x3 subgrid centered around non-border cells in the input grid.

**Complexity**

- Time complexity: O(n^2)

- Space complexity: O(n^2)

**Approach: Sliding Window (Space Optimized)**

- We optimized the space by not creating a new `n x n` matrix but instead resizing our given input matrix `grid` in-place.

**Complexity**

- Time complexity: O(n^2)

- Space complexity: O(1)

_Explanation source: [original post](https://leetcode.com/problems/largest-local-values-in-a-matrix/solutions/5145182/)_

```java
import java.util.*;

public class Solution2373_LargestLocalValuesInAMatrix {
    // Return the maximum values in the 3 x 3 matrix with top-left as (x, y).
    private int findMax(int[][] grid, int x, int y) {
        int maxElement = 0;
        for (int i = x; i < x + 3; i++) {
            for (int j = y; j < y + 3; j++) {
                maxElement = Math.max(maxElement, grid[i][j]);
            }
        }
        
        return maxElement;
    }
    
    public int[][] largestLocal(int[][] grid) {
        int N = grid.length;
        
        int[][] maxLocal = new int[N - 2][N - 2];
        for (int i = 0; i < N - 2; i++) {
            for (int j = 0; j < N - 2; j++) {
                maxLocal[i][j] = findMax(grid, i, j);
            }
        }
        
        return maxLocal;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2373_LargestLocalValuesInAMatrixTest.java`](../../../../../../test/java/leetcode/matrix/lc_2373_largest_local_values_in_a_matrix/java/Solution2373_LargestLocalValuesInAMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
