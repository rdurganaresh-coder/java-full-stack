<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3239 — Minimum Number of Flips to Make Binary Grid Palindromic I

### *Sliding Window & Two Pointers · Array, Two Pointers, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3239** | 🟡 Medium | Array, Two Pointers, Matrix | [`Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI.java`](./Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI.java) | [Open Problem](https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` binary matrix `grid`.

A row or column is considered **palindromic** if its values read the same forward and backward.

You can **flip** any number of cells in `grid` from `0` to `1`, or from `1` to `0`.

Return the **minimum** number of cells that need to be flipped to make **either** all rows **palindromic** or all columns **palindromic**.

**Example 1:**

**Input:** grid = [[1,0,0],[0,0,0],[0,0,1]]

**Output:** 2

**Explanation:**

![](./images/lc_3239_minimum_number_of_flips_to_make_binary_grid_palindromic_i_img1.png)

Flipping the highlighted cells makes all the rows palindromic.

**Example 2:**

**Input:** grid = [[0,1],[0,1],[0,0]]

**Output:** 1

**Explanation:**

![](./images/lc_3239_minimum_number_of_flips_to_make_binary_grid_palindromic_i_img2.png)

Flipping the highlighted cell makes all the columns palindromic.

**Example 3:**

**Input:** grid = [[1],[0]]

**Output:** 0

**Explanation:**

All rows are already palindromic.

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m * n <= 2 * 10^5`
  * `0 <= grid[i][j] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Simple || Almost 96% Beats || Easy to Understand — [`Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI.java`](./Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/minimum-number-of-flips-to-make-binary-grid-palindromic-i/solutions/6576166/)_

```java
import java.util.*;

public class Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicI {
    public int minFlips(int[][] grid) {
        int rowcount = 0;
        for(int i = 0; i < grid.length; i++) {
            int start = 0, end = grid[i].length - 1;

            while(start < end) {
                if(grid[i][start] != grid[i][end]) rowcount++;
                start++; end--;
            }
        }

        int columncount = 0;
        for(int i = 0; i < grid[0].length; i++) {
            int start = 0, end = grid.length - 1;

            while(start < end) {
                if(grid[start][i] != grid[end][i]) columncount++;
                start++; end--;
            }
        }

        if(rowcount > columncount) return columncount;
        else return rowcount;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicITest.java`](../../../../../../test/java/leetcode/two_pointers/lc_3239_minimum_number_of_flips_to_make_binary_grid_palindromic_i/java/Solution3239_MinimumNumberOfFlipsToMakeBinaryGridPalindromicITest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
