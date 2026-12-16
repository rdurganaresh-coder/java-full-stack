<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #1252 — Cells with Odd Values in a Matrix

### *Bit Manipulation & Math · Array, Math, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1252** | 🟢 Easy | Array, Math, Simulation | [`Solution1252_CellsWithOddValuesInAMatrix.java`](./Solution1252_CellsWithOddValuesInAMatrix.java) | [Open Problem](https://leetcode.com/problems/cells-with-odd-values-in-a-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an `m x n` matrix that is initialized to all `0`'s. There is also a 2D array `indices` where each `indices[i] = [r_i, c_i]` represents a **0-indexed location** to perform some increment operations on the matrix.

For each location `indices[i]`, do **both** of the following:

  1. Increment **all** the cells on row `r_i`.
  2. Increment **all** the cells on column `c_i`.



Given `m`, `n`, and `indices`, return _the**number of odd-valued cells** in the matrix after applying the increment to all locations in _`indices`.

**Example 1:**

![](./images/lc_1252_cells_with_odd_values_in_a_matrix_img1.png)
    
    
    **Input:** m = 2, n = 3, indices = [[0,1],[1,1]]
    **Output:** 6
    **Explanation:** Initial matrix = [[0,0,0],[0,0,0]].
    After applying first increment it becomes [[1,2,1],[0,1,0]].
    The final matrix is [[1,3,1],[1,3,1]], which contains 6 odd numbers.
    

**Example 2:**

![](./images/lc_1252_cells_with_odd_values_in_a_matrix_img2.png)
    
    
    **Input:** m = 2, n = 2, indices = [[1,1],[0,0]]
    **Output:** 0
    **Explanation:** Final matrix = [[2,2],[2,2]]. There are no odd numbers in the final matrix.
    

**Constraints:**

  * `1 <= m, n <= 50`
  * `1 <= indices.length <= 100`
  * `0 <= r_i < m`
  * `0 <= c_i < n`



**Follow up:** Could you solve this in `O(n + m + indices.length)` time with only `O(n + m)` extra space?

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1252_CellsWithOddValuesInAMatrix.java`](./Solution1252_CellsWithOddValuesInAMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Steps:
1) Count how many times each row and column is incremented using row and column array.
2) Add row and col value to get corresponding array element value.
3) If it\'s odd increment counter

_Explanation source: [original post](https://leetcode.com/problems/cells-with-odd-values-in-a-matrix/solutions/431013/)_

```java
import java.util.*;

public class Solution1252_CellsWithOddValuesInAMatrix {
    public int oddCells(int m, int n, int[][] indices) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1252_CellsWithOddValuesInAMatrixTest.java`](../../../../../../test/java/leetcode/math_bits/lc_1252_cells_with_odd_values_in_a_matrix/java/Solution1252_CellsWithOddValuesInAMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
