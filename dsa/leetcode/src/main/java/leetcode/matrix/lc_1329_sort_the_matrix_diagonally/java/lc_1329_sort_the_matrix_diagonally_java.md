<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1329 — Sort the Matrix Diagonally

### *Matrices & Grids · Array, Sorting, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1329** | 🟡 Medium | Array, Sorting, Matrix | [`Solution1329_SortTheMatrixDiagonally.java`](./Solution1329_SortTheMatrixDiagonally.java) | [Open Problem](https://leetcode.com/problems/sort-the-matrix-diagonally/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

A **matrix diagonal** is a diagonal line of cells starting from some cell in either the topmost row or leftmost column and going in the bottom-right direction until reaching the matrix's end. For example, the **matrix diagonal** starting from `mat[2][0]`, where `mat` is a `6 x 3` matrix, includes cells `mat[2][0]`, `mat[3][1]`, and `mat[4][2]`.

Given an `m x n` matrix `mat` of integers, sort each **matrix diagonal** in ascending order and return _the resulting matrix_.

**Example 1:**

![](./images/lc_1329_sort_the_matrix_diagonally_img1.png)
    
    
    **Input:** mat = [[3,3,1,1],[2,2,1,2],[1,1,1,2]]
    **Output:** [[1,1,1,1],[1,2,2,2],[1,2,3,3]]
    

**Example 2:**
    
    
    **Input:** mat = [[11,25,66,1,69,7],[23,55,17,45,15,52],[75,31,36,44,58,8],[22,27,33,25,68,4],[84,28,14,11,5,50]]
    **Output:** [[5,17,4,1,52,7],[11,11,25,45,8,69],[14,23,25,44,58,15],[22,27,31,36,50,66],[84,28,75,33,55,68]]
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 100`
  * `1 <= mat[i][j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1329_SortTheMatrixDiagonally.java`](./Solution1329_SortTheMatrixDiagonally.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Explanation**

`A[i][j]` on the same diagonal have same value of `i - j`
For each diagonal,
put its elements together, sort, and set them back.
<br>

**Complexity**

Time `O(MNlogD)`, where `D` is the length of diagonal with `D = min(M,N)`.
Space `O(MN)`
<br>

**Java**
By @hiepit

**C++**

**Python:**

_Explanation source: [original post](https://leetcode.com/problems/sort-the-matrix-diagonally/solutions/489749/)_

```java
import java.util.*;

public class Solution1329_SortTheMatrixDiagonally {
    public int[][] diagonalSort(int[][] mat) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1329_SortTheMatrixDiagonallyTest.java`](../../../../../../test/java/leetcode/matrix/lc_1329_sort_the_matrix_diagonally/java/Solution1329_SortTheMatrixDiagonallyTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
