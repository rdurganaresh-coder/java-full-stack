<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #2133 — Check if Every Row and Column Contains All Numbers

### *Matrices & Grids · Array, Hash Table, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2133** | 🟢 Easy | Array, Hash Table, Matrix | [`Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers.java`](./Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers.java) | [Open Problem](https://leetcode.com/problems/check-if-every-row-and-column-contains-all-numbers/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

An `n x n` matrix is **valid** if every row and every column contains **all** the integers from `1` to `n` (**inclusive**).

Given an `n x n` integer matrix `matrix`, return `true` _if the matrix is**valid**._ Otherwise, return `false`.

**Example 1:**

![](./images/lc_2133_check_if_every_row_and_column_contains_all_numbers_img1.png)
    
    
    **Input:** matrix = [[1,2,3],[3,1,2],[2,3,1]]
    **Output:** true
    **Explanation:** In this case, n = 3, and every row and column contains the numbers 1, 2, and 3.
    Hence, we return true.
    

**Example 2:**

![](./images/lc_2133_check_if_every_row_and_column_contains_all_numbers_img2.png)
    
    
    **Input:** matrix = [[1,1,1],[1,2,3],[1,2,3]]
    **Output:** false
    **Explanation:** In this case, n = 3, but the first row and the first column do not contain the numbers 2 or 3.
    Hence, we return false.
    

**Constraints:**

  * `n == matrix.length == matrix[i].length`
  * `1 <= n <= 100`
  * `1 <= matrix[i][j] <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers.java`](./Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Q & A**

Q: How does declaring sets inside 1st loop different from declaring ouside the loops?
A: They only exist during each iteration of the outer loop; Therefore, we do NOT need to clear them after each iteration. Otherwise their life cycle will NOT terminate till the end of the whole code, and also we have to clear them after each iteration of outer for loop.

**End of Q & A**

----

**Method 1: Use HashSet to check each row / column**

Credit to **@uprightclear** for improvement of Java code.

----

**Method 2: BitSet/bytearray**

**Analysis:**

Time: `O(n * n)`, space: O(n), where `n = matrix.length`.

_Explanation source: [original post](https://leetcode.com/problems/check-if-every-row-and-column-contains-all-numbers/solutions/1677019/)_

```java
import java.util.*;

public class Solution2133_CheckIfEveryRowAndColumnContainsAllNumbers {
    public boolean checkValid(int[][] matrix) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2133_CheckIfEveryRowAndColumnContainsAllNumbersTest.java`](../../../../../../test/java/leetcode/matrix/lc_2133_check_if_every_row_and_column_contains_all_numbers/java/Solution2133_CheckIfEveryRowAndColumnContainsAllNumbersTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
