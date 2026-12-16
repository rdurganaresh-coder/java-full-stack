<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #3033 — Modify the Matrix

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3033** | 🟢 Easy | Array, Matrix | [`Solution3033_ModifyTheMatrix.java`](./Solution3033_ModifyTheMatrix.java) | [Open Problem](https://leetcode.com/problems/modify-the-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a **0-indexed** `m x n` integer matrix `matrix`, create a new **0-indexed** matrix called `answer`. Make `answer` equal to `matrix`, then replace each element with the value `-1` with the **maximum** element in its respective column.

Return _the matrix_ `answer`.

**Example 1:**

![](./images/lc_3033_modify_the_matrix_img1.png)
    
    
    **Input:** matrix = [[1,2,-1],[4,-1,6],[7,8,9]]
    **Output:** [[1,2,9],[4,8,6],[7,8,9]]
    **Explanation:** The diagram above shows the elements that are changed (in blue).
    - We replace the value in the cell [1][1] with the maximum value in the column 1, that is 8.
    - We replace the value in the cell [0][2] with the maximum value in the column 2, that is 9.
    

**Example 2:**

![](./images/lc_3033_modify_the_matrix_img2.png)
    
    
    **Input:** matrix = [[3,-1],[5,2]]
    **Output:** [[3,2],[5,2]]
    **Explanation:** The diagram above shows the elements that are changed (in blue).
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `2 <= m, n <= 50`
  * `-1 <= matrix[i][j] <= 100`
  * The input is generated such that each column contains at least one non-negative integer.

---

## ☕ Java Solutions

### 💡 Approach 1: 100% beat in java very easiest code 😊. — [`Solution3033_ModifyTheMatrix.java`](./Solution3033_ModifyTheMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

---
**PLEASE UPVOTE IF YOU LIKE IT \u2705**

---

---
**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

The goal of the code is to create a new matrix, initially identical to the input matrix, and then replace every occurrence of -1 in this new matrix with the maximum value in its respective column.

---
**Approach**

<!-- Describe your approach to solving the problem. -->

Initialize a new matrix "ans" of size m x n, initially filled with zeros.
Create a vector "col" of size n, initialized with -1, to store the maximum element in each column.
Iterate through each column of the matrix.
Copy the elements from the original matrix to the "ans" matrix.
Update the "col" vector by finding the maximum element in the current column.
Iterate through each element in the "ans" matrix.
If the element is -1, replace it with the maximum value from its corresponding column stored in the "col" vector.
Return the modified "ans" matrix.
In simpler terms, the code first copies the input matrix to a new matrix. Then, it finds the maximum element in each column and replaces any -1 in the new matrix with the maximum value from its respective column.

---

**Complexity**

- Time complexity: O(M*N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(M*N)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

---

---

_Explanation source: [original post](https://leetcode.com/problems/modify-the-matrix/solutions/4708917/)_

```java
import java.util.*;

public class Solution3033_ModifyTheMatrix {
    public int[][] modifiedMatrix(int[][] matrix) {
        int[][] ans = new int[matrix.length][matrix[0].length];

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                if (matrix[i][j] == -1) {
                    // If the current cell is -1, update it to the maximum value in its column.
                    ans[i][j] = matrix[i][j];

                    for (int k = 0; k < matrix.length; k++) {
                        if (ans[i][j] < matrix[k][j]) {
                            ans[i][j] = matrix[k][j];
                        }
                    }

                } else {
                    ans[i][j] = matrix[i][j]; // Copy the value for cells not equal to -1.
                }
            }
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3033_ModifyTheMatrixTest.java`](../../../../../../test/java/leetcode/matrix/lc_3033_modify_the_matrix/java/Solution3033_ModifyTheMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
