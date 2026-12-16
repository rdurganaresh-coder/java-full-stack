<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1351 — Count Negative Numbers in a Sorted Matrix

### *Binary Search · Array, Binary Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1351** | 🟢 Easy | Array, Binary Search, Matrix | [`Solution1351_CountNegativeNumbersInASortedMatrix.java`](./Solution1351_CountNegativeNumbersInASortedMatrix.java) | [Open Problem](https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `m x n` matrix `grid` which is sorted in non-increasing order both row-wise and column-wise, return _the number of**negative** numbers in_ `grid`.

**Example 1:**
    
    
    **Input:** grid = [[4,3,2,-1],[3,2,1,-1],[1,1,-1,-2],[-1,-1,-2,-3]]
    **Output:** 8
    **Explanation:** There are 8 negatives number in the matrix.
    

**Example 2:**
    
    
    **Input:** grid = [[3,2],[1,0]]
    **Output:** 0
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 100`
  * `-100 <= grid[i][j] <= 100`



**Follow up:** Could you find an `O(n + m)` solution?

---

## ☕ Java Solutions

### 💡 Approach 1: B K's Solution (100% Beats🚀|| 0ms Code💢|| Handwritten Explanations🎯) — [`Solution1351_CountNegativeNumbersInASortedMatrix.java`](./Solution1351_CountNegativeNumbersInASortedMatrix.java)

#### 📝 Explanation

**Approach 1**

**Beats**

**Approach 2**

**See as a triangle**

_Explanation source: [original post](https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/solutions/7444278/)_

```java
import java.util.*;

public class Solution1351_CountNegativeNumbersInASortedMatrix {
    public int countNegatives(int[][] grid) {
        int count = 0;
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[i].length; j++) {
                if(grid[i][j] < 0) {
                    count += grid[i].length - j;
                    break;
                }
            }
        }       
        return count;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1351_CountNegativeNumbersInASortedMatrixTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1351_count_negative_numbers_in_a_sorted_matrix/java/Solution1351_CountNegativeNumbersInASortedMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
