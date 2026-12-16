<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2245 — Maximum Trailing Zeros in a Cornered Path

### *Matrices & Grids · Array, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2245** | 🟡 Medium | Array, Matrix, Prefix Sum | [`Solution2245_MaximumTrailingZerosInACorneredPath.java`](./Solution2245_MaximumTrailingZerosInACorneredPath.java) | [Open Problem](https://leetcode.com/problems/maximum-trailing-zeros-in-a-cornered-path/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `grid` of size `m x n`, where each cell contains a positive integer.

A **cornered path** is defined as a set of adjacent cells with **at most** one turn. More specifically, the path should exclusively move either **horizontally** or **vertically** up to the turn (if there is one), without returning to a previously visited cell. After the turn, the path will then move exclusively in the **alternate** direction: move vertically if it moved horizontally, and vice versa, also without returning to a previously visited cell.

The **product** of a path is defined as the product of all the values in the path.

Return _the**maximum** number of **trailing zeros** in the product of a cornered path found in _`grid`.

Note:

  * **Horizontal** movement means moving in either the left or right direction.
  * **Vertical** movement means moving in either the up or down direction.



**Example 1:**

![](./images/lc_2245_maximum_trailing_zeros_in_a_cornered_path_img1.jpg)
    
    
    **Input:** grid = [[23,17,15,3,20],[8,1,20,27,11],[9,4,6,2,21],[40,9,1,10,6],[22,7,4,5,3]]
    **Output:** 3
    **Explanation:** The grid on the left shows a valid cornered path.
    It has a product of 15 * 20 * 6 * 1 * 10 = 18000 which has 3 trailing zeros.
    It can be shown that this is the maximum trailing zeros in the product of a cornered path.
    
    The grid in the middle is not a cornered path as it has more than one turn.
    The grid on the right is not a cornered path as it requires a return to a previously visited cell.
    

**Example 2:**

![](./images/lc_2245_maximum_trailing_zeros_in_a_cornered_path_img2.jpg)
    
    
    **Input:** grid = [[4,3,2],[7,6,1],[8,8,8]]
    **Output:** 0
    **Explanation:** The grid is shown in the figure above.
    There are no cornered paths in the grid that result in a product with a trailing zero.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 10^5`
  * `1 <= m * n <= 10^5`
  * `1 <= grid[i][j] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2245_MaximumTrailingZerosInACorneredPath.java`](./Solution2245_MaximumTrailingZerosInACorneredPath.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

HINT1:
if we want to get the number of trailing zeros, we only need to figure out how many 5 and 2 the product has.

HINT2:
For each element as a corner, we have 4 directions and we need to combine any of the 2 to get a valid path.  So every corner has 6 different paths.

1.
0 1 0 0
0 1 0 0
0 1 0 0
0 1 0 0

2.
0 1 0 0
0 1 1 1
0 0 0 0
0 0 0 0

3.
0 1 0 0
1 1 0 0
0 0 0 0
0 0 0 0

4.
0 0 0 0
1 1 1 1
0 0 0 0
0 0 0 0

5.
0 0 0 0
1 1 0 0
0 1 0 0
0 1 0 0

6.
0 0 0 0
0 1 1 1
0 1 0 0
0 1 0 0

_Explanation source: [original post](https://leetcode.com/problems/maximum-trailing-zeros-in-a-cornered-path/solutions/1956582/)_

```java
import java.util.*;

public class Solution2245_MaximumTrailingZerosInACorneredPath {
    public int maxTrailingZeros(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2245_MaximumTrailingZerosInACorneredPathTest.java`](../../../../../../test/java/leetcode/matrix/lc_2245_maximum_trailing_zeros_in_a_cornered_path/java/Solution2245_MaximumTrailingZerosInACorneredPathTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
