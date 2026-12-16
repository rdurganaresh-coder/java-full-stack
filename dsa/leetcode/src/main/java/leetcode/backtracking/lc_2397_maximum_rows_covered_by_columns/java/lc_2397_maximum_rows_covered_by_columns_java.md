<a id="top"></a>

[← Back to Backtracking](../../README.md)

<div align="center">

# 🧩 #2397 — Maximum Rows Covered by Columns

### *Backtracking · Array, Backtracking, Bit Manipulation, Matrix, Enumeration*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2397** | 🟡 Medium | Array, Backtracking, Bit Manipulation, Matrix, Enumeration | [`Solution2397_MaximumRowsCoveredByColumns.java`](./Solution2397_MaximumRowsCoveredByColumns.java) | [Open Problem](https://leetcode.com/problems/maximum-rows-covered-by-columns/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary matrix `matrix` and an integer `numSelect`.

Your goal is to select exactly `numSelect` **distinct** columns from `matrix` such that you cover as many rows as possible.

A row is considered **covered** if all the `1`'s in that row are also part of a column that you have selected. If a row does not have any `1`s, it is also considered covered.

More formally, let us consider `selected = {c_1, c_2, ...., c_numSelect}` as the set of columns selected by you. A row `i` is **covered** by `selected` if:

  * For each cell where `matrix[i][j] == 1`, the column `j` is in `selected`.
  * Or, no cell in row `i` has a value of `1`.



Return the **maximum** number of rows that can be **covered** by a set of `numSelect` columns.

**Example 1:**

![](./images/lc_2397_maximum_rows_covered_by_columns_img1.png)

**Input:** matrix = [[0,0,0],[1,0,1],[0,1,1],[0,0,1]], numSelect = 2

**Output:** 3

**Explanation:**

One possible way to cover 3 rows is shown in the diagram above.  
We choose s = {0, 2}.  
\- Row 0 is covered because it has no occurrences of 1.  
\- Row 1 is covered because the columns with value 1, i.e. 0 and 2 are present in s.  
\- Row 2 is not covered because matrix[2][1] == 1 but 1 is not present in s.  
\- Row 3 is covered because matrix[2][2] == 1 and 2 is present in s.  
Thus, we can cover three rows.  
Note that s = {1, 2} will also cover 3 rows, but it can be shown that no more than three rows can be covered.

**Example 2:**

![](./images/lc_2397_maximum_rows_covered_by_columns_img2.png)

**Input:** matrix = [[1],[0]], numSelect = 1

**Output:** 2

**Explanation:**

Selecting the only column will result in both rows being covered since the entire matrix is selected.

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 12`
  * `matrix[i][j]` is either `0` or `1`.
  * `1 <= numSelect <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2397_MaximumRowsCoveredByColumns.java`](./Solution2397_MaximumRowsCoveredByColumns.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Approach - if you look at problem in little deep , you can directly see that for each column we have two option
1. pick that column (if picked then, go to next index and increased the count of total picked column)
2.  Not pick that column (if not picked, got to next step in this case since we have not picked it total count is not going to increase).

**Base Condition Explanation**
Think logically when we are going to hit base i,e {index == matrix[0].length} simple.
and if base condition is met that we need to do, we need to calculate total of rows covered with currently selected column.

_Explanation source: [original post](https://leetcode.com/problems/maximum-rows-covered-by-columns/solutions/2535548/)_

```java
import java.util.*;

public class Solution2397_MaximumRowsCoveredByColumns {
    public int maximumRows(int[][] matrix, int numSelect) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2397_MaximumRowsCoveredByColumnsTest.java`](../../../../../../test/java/leetcode/backtracking/lc_2397_maximum_rows_covered_by_columns/java/Solution2397_MaximumRowsCoveredByColumnsTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
