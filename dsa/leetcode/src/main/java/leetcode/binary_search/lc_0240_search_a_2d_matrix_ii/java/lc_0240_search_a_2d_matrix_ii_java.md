<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #240 — Search a 2D Matrix II

### *Binary Search · Array, Binary Search, Divide and Conquer, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#240** | 🟡 Medium | Array, Binary Search, Divide and Conquer, Matrix | [`Solution0240_SearchA2dMatrixIi.java`](./Solution0240_SearchA2dMatrixIi.java) | [Open Problem](https://leetcode.com/problems/search-a-2d-matrix-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Write an efficient algorithm that searches for a value `target` in an `m x n` integer matrix `matrix`. This matrix has the following properties:

  * Integers in each row are sorted in ascending from left to right.
  * Integers in each column are sorted in ascending from top to bottom.



**Example 1:**

![](./images/lc_0240_search_a_2d_matrix_ii_img1.jpg)
    
    
    **Input:** matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 5
    **Output:** true
    

**Example 2:**

![](./images/lc_0240_search_a_2d_matrix_ii_img2.jpg)
    
    
    **Input:** matrix = [[1,4,7,11,15],[2,5,8,12,19],[3,6,9,16,22],[10,13,14,17,24],[18,21,23,26,30]], target = 20
    **Output:** false
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= n, m <= 300`
  * `-10^9 <= matrix[i][j] <= 10^9`
  * All the integers in each row are **sorted** in ascending order.
  * All the integers in each column are **sorted** in ascending order.
  * `-10^9 <= target <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution0240_SearchA2dMatrixIi.java`](./Solution0240_SearchA2dMatrixIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

We start search the matrix from top right corner, initialize the current position to top right corner, if the target is greater than the value in current position, then the target can not be in entire row of current position because the row is sorted, if the target is less than the value in current position, then the target can not in the entire column because the column is sorted too. We can rule out one row or one column each time, so the time complexity is O(m+n).

    public class Solution {
        public boolean searchMatrix(int[][] matrix, int target) {
            if(matrix == null || matrix.length < 1 || matrix[0].length <1) {
                return false;
            }
            int col = matrix[0].length-1;
            int row = 0;
            while(col >= 0 && row <= matrix.length-1) {
                if(target == matrix[row][col]) {
                    return true;
                } else if(target < matrix[row][col]) {
                    col--;
                } else if(target > matrix[row][col]) {
                    row++;
                }
            }
            return false;
        }
    }

_Explanation source: [original post](https://leetcode.com/problems/search-a-2d-matrix-ii/solutions/66140/)_

```java
import java.util.*;

public class Solution0240_SearchA2dMatrixIi {
    public boolean searchMatrix(int[][] matrix, int target) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0240_SearchA2dMatrixIiTest.java`](../../../../../../test/java/leetcode/binary_search/lc_0240_search_a_2d_matrix_ii/java/Solution0240_SearchA2dMatrixIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
