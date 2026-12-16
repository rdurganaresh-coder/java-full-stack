<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2732 — Find a Good Subset of the Matrix

### *Matrices & Grids · Array, Hash Table, Bit Manipulation, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2732** | 🔴 Hard | Array, Hash Table, Bit Manipulation, Matrix | [`Solution2732_FindAGoodSubsetOfTheMatrix.java`](./Solution2732_FindAGoodSubsetOfTheMatrix.java) | [Open Problem](https://leetcode.com/problems/find-a-good-subset-of-the-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `m x n` binary matrix `grid`.

Let us call a **non-empty** subset of rows **good** if the sum of each column of the subset is at most half of the length of the subset.

More formally, if the length of the chosen subset of rows is `k`, then the sum of each column should be at most `floor(k / 2)`.

Return _an integer array that contains row indices of a good subset sorted in**ascending** order._

If there are multiple good subsets, you can return any of them. If there are no good subsets, return an empty array.

A **subset** of rows of the matrix `grid` is any matrix that can be obtained by deleting some (possibly none or all) rows from `grid`.

**Example 1:**
    
    
    **Input:** grid = [[0,1,1,0],[0,0,0,1],[1,1,1,1]]
    **Output:** [0,1]
    **Explanation:** We can choose the 0^th and 1^st rows to create a good subset of rows.
    The length of the chosen subset is 2.
    - The sum of the 0^th column is 0 + 0 = 0, which is at most half of the length of the subset.
    - The sum of the 1^st column is 1 + 0 = 1, which is at most half of the length of the subset.
    - The sum of the 2^nd column is 1 + 0 = 1, which is at most half of the length of the subset.
    - The sum of the 3^rd column is 0 + 1 = 1, which is at most half of the length of the subset.
    

**Example 2:**
    
    
    **Input:** grid = [[0]]
    **Output:** [0]
    **Explanation:** We can choose the 0^th row to create a good subset of rows.
    The length of the chosen subset is 1.
    - The sum of the 0^th column is 0, which is at most half of the length of the subset.
    

**Example 3:**
    
    
    **Input:** grid = [[1,1,1],[1,1,1]]
    **Output:** []
    **Explanation:** It is impossible to choose any subset of rows to create a good subset.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m <= 10^4`
  * `1 <= n <= 5`
  * `grid[i][j]` is either `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2732_FindAGoodSubsetOfTheMatrix.java`](./Solution2732_FindAGoodSubsetOfTheMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

1. If there is an all `0`s row, it is one of the solutions.
2. Otherwise, if there are a pair of two rows that the `AND` operation between them is `0`, then it is one of the solutions.
3. Since `n <= 5`, we can use a `HashMap/dict` to store visited `row`(which can be converted to an int) and corresponding `row number`, and traverse all numbers within `2 ^ 5 - 1 = 31` to find current number\'s pair.

**Analysis**

Time: `O(m * 2 ^ n)`, space: `O(m)`.

_Explanation source: [original post](https://leetcode.com/problems/find-a-good-subset-of-the-matrix/solutions/3622298/)_

```java
import java.util.*;

public class Solution2732_FindAGoodSubsetOfTheMatrix {
    public List<Integer> goodSubsetofBinaryMatrix(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2732_FindAGoodSubsetOfTheMatrixTest.java`](../../../../../../test/java/leetcode/matrix/lc_2732_find_a_good_subset_of_the_matrix/java/Solution2732_FindAGoodSubsetOfTheMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
