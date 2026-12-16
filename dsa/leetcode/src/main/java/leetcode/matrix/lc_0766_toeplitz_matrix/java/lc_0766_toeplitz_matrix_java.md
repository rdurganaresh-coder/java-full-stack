<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #766 — Toeplitz Matrix

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#766** | 🟢 Easy | Array, Matrix | [`Solution0766_ToeplitzMatrix.java`](./Solution0766_ToeplitzMatrix.java) | [Open Problem](https://leetcode.com/problems/toeplitz-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` `matrix`, return  _`true` if the matrix is Toeplitz. Otherwise, return `false`._

A matrix is **Toeplitz** if every diagonal from top-left to bottom-right has the same elements.

**Example 1:**

![](./images/lc_0766_toeplitz_matrix_img1.jpg)
    
    
    **Input:** matrix = [[1,2,3,4],[5,1,2,3],[9,5,1,2]]
    **Output:** true
    **Explanation:**
    In the above grid, the diagonals are:
    "[9]", "[5, 5]", "[1, 1, 1]", "[2, 2, 2]", "[3, 3]", "[4]".
    In each diagonal all elements are the same, so the answer is True.
    

**Example 2:**

![](./images/lc_0766_toeplitz_matrix_img2.jpg)
    
    
    **Input:** matrix = [[1,2],[2,2]]
    **Output:** false
    **Explanation:**
    The diagonal "[1, 2]" has different elements.
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 20`
  * `0 <= matrix[i][j] <= 99`



**Follow up:**

  * What if the `matrix` is stored on disk, and the memory is limited such that you can only load at most one row of the matrix into the memory at once?
  * What if the `matrix` is so large that you can only load up a partial row into the memory at once?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0766_ToeplitzMatrix.java`](./Solution0766_ToeplitzMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

For Follow-Up refer this leetcode post: https://leetcode.com/problems/toeplitz-matrix/discuss/271388/Java-Solution-for-Follow-Up-1-and-2

_Explanation source: [original post](https://leetcode.com/problems/toeplitz-matrix/solutions/1494954/)_

```java
import java.util.*;

public class Solution0766_ToeplitzMatrix {
    public boolean isToeplitzMatrix(int[][] matrix) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0766_ToeplitzMatrixTest.java`](../../../../../../test/java/leetcode/matrix/lc_0766_toeplitz_matrix/java/Solution0766_ToeplitzMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
