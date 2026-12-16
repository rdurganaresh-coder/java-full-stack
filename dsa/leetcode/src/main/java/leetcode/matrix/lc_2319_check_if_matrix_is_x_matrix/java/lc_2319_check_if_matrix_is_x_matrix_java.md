<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2319 — Check if Matrix Is X-Matrix

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2319** | 🟢 Easy | Array, Matrix | [`Solution2319_CheckIfMatrixIsXMatrix.java`](./Solution2319_CheckIfMatrixIsXMatrix.java) | [Open Problem](https://leetcode.com/problems/check-if-matrix-is-x-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A square matrix is said to be an **X-Matrix** if **both** of the following conditions hold:

  1. All the elements in the diagonals of the matrix are **non-zero**.
  2. All other elements are 0.



Given a 2D integer array `grid` of size `n x n` representing a square matrix, return `true` _if_`grid` _is an X-Matrix_. Otherwise, return `false`.

**Example 1:**

![](./images/lc_2319_check_if_matrix_is_x_matrix_img1.jpg)
    
    
    **Input:** grid = [[2,0,0,1],[0,3,1,0],[0,5,2,0],[4,0,0,2]]
    **Output:** true
    **Explanation:** Refer to the diagram above. 
    An X-Matrix should have the green elements (diagonals) be non-zero and the red elements be 0.
    Thus, grid is an X-Matrix.
    

**Example 2:**

![](./images/lc_2319_check_if_matrix_is_x_matrix_img2.jpg)
    
    
    **Input:** grid = [[5,7,0],[0,3,1],[0,5,0]]
    **Output:** false
    **Explanation:** Refer to the diagram above.
    An X-Matrix should have the green elements (diagonals) be non-zero and the red elements be 0.
    Thus, grid is not an X-Matrix.
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `3 <= n <= 100`
  * `0 <= grid[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2319_CheckIfMatrixIsXMatrix.java`](./Solution2319_CheckIfMatrixIsXMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

In a row left diagnoal element will be at where **i and j are same** and right diagnoal will be at j elements from the right most column **i.e. (N-1)-j** and we need to take absolute value of this as after N/2 rows at some point j will become a bigger value than N-1.

_Explanation source: [original post](https://leetcode.com/problems/check-if-matrix-is-x-matrix/solutions/2198349/)_

```java
import java.util.*;

public class Solution2319_CheckIfMatrixIsXMatrix {
    public boolean checkXMatrix(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2319_CheckIfMatrixIsXMatrixTest.java`](../../../../../../test/java/leetcode/matrix/lc_2319_check_if_matrix_is_x_matrix/java/Solution2319_CheckIfMatrixIsXMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
