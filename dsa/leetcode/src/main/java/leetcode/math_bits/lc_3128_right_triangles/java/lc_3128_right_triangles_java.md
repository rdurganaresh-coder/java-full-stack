<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3128 — Right Triangles

### *Bit Manipulation & Math · Array, Hash Table, Math, Combinatorics, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3128** | 🟡 Medium | Array, Hash Table, Math, Combinatorics, Counting | [`Solution3128_RightTriangles.java`](./Solution3128_RightTriangles.java) | [Open Problem](https://leetcode.com/problems/right-triangles/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D boolean matrix `grid`.

A collection of 3 elements of `grid` is a **right triangle** if one of its elements is in the **same row** with another element and in the **same column** with the third element. The 3 elements may **not** be next to each other.

Return an integer that is the number of **right triangles** that can be made with 3 elements of `grid` such that **all** of them have a value of 1.

**Example 1:**

0 | 1 | 0  
---|---|---  
0 | 1 | 1  
0 | 1 | 0  
0 | 1 | 0  
---|---|---  
0 | 1 | 1  
0 | 1 | 0  
0 | 1 | 0  
---|---|---  
0 | 1 | 1  
0 | 1 | 0  
  
**Input:** grid = [[0,1,0],[0,1,1],[0,1,0]]

**Output:** 2

**Explanation:**

There are two right triangles with elements of the value 1. Notice that the blue ones do **not** form a right triangle because the 3 elements are in the same column.

**Example 2:**

1 | 0 | 0 | 0  
---|---|---|---  
0 | 1 | 0 | 1  
1 | 0 | 0 | 0  
  
**Input:** grid = [[1,0,0,0],[0,1,0,1],[1,0,0,0]]

**Output:** 0

**Explanation:**

There are no right triangles with elements of the value 1. Notice that the blue ones do **not** form a right triangle.

**Example 3:**

1 | 0 | 1  
---|---|---  
1 | 0 | 0  
1 | 0 | 0  
1 | 0 | 1  
---|---|---  
1 | 0 | 0  
1 | 0 | 0  
  
**Input:** grid = [[1,0,1],[1,0,0],[1,0,0]]

**Output:** 2

**Explanation:**

There are two right triangles with elements of the value 1.

**Constraints:**

  * `1 <= grid.length <= 1000`
  * `1 <= grid[i].length <= 1000`
  * `0 <= grid[i][j] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution3128_RightTriangles.java`](./Solution3128_RightTriangles.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

First we counts the number of ones in each row and column. We then iterates over each cell and calculates the number of right triangles that can be formed with that cell as the right-angle vertex. We just sums up those triangles to get the res. (to recap we just know we can do a triangle with a cell at coord x, y if there is a 1 in the same column and a 1 in the same row)

**Iteration through example**

1 1 0 0
0 1 0 1
1 0 0 0

Initialization:

rows = 3, cols = 4
row_counts = [0, 0, 0], col_counts = [0, 0, 0, 0]

Counting Ones:

Iterating through the array:
Ones are at (0, 0), (0, 1), (1, 1), (1, 3), (2, 0).
row_counts = [2, 2, 1], col_counts = [2, 2, 0, 1]

(0, 0): (row_counts[0] - 1) * (col_counts[0] - 1) = 1 * 1 = 1
(0, 1): (row_counts[0] - 1) * (col_counts[1] - 1) = 1 * 1 = 1
(1, 1): (row_counts[1] - 1) * (col_counts[1] - 1) = 1 * 1 = 1
(1, 3): (row_counts[1] - 1) * (col_counts[3] - 1) = 1 * 0 = 0
(2, 0): (row_counts[2] - 1) * (col_counts[0] - 1) = 0 * 1 = 0
Summing up these counts: 1 + 1 + 1 + 0 + 0 = 3

_Explanation source: [original post](https://leetcode.com/problems/right-triangles/solutions/5080160/)_

```java
import java.util.*;

public class Solution3128_RightTriangles {
    public long numberOfRightTriangles(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3128_RightTrianglesTest.java`](../../../../../../test/java/leetcode/math_bits/lc_3128_right_triangles/java/Solution3128_RightTrianglesTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
