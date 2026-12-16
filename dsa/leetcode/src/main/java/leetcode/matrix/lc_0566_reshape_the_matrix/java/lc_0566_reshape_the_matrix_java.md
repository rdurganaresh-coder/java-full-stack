<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #566 — Reshape the Matrix

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#566** | 🟢 Easy | Array, Matrix, Simulation | [`Solution0566_ReshapeTheMatrix.java`](./Solution0566_ReshapeTheMatrix.java) | [Open Problem](https://leetcode.com/problems/reshape-the-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

In MATLAB, there is a handy function called `reshape` which can reshape an `m x n` matrix into a new one with a different size `r x c` keeping its original data.

You are given an `m x n` matrix `mat` and two integers `r` and `c` representing the number of rows and the number of columns of the wanted reshaped matrix.

The reshaped matrix should be filled with all the elements of the original matrix in the same row-traversing order as they were.

If the `reshape` operation with given parameters is possible and legal, output the new reshaped matrix; Otherwise, output the original matrix.

**Example 1:**

![](./images/lc_0566_reshape_the_matrix_img1.jpg)
    
    
    **Input:** mat = [[1,2],[3,4]], r = 1, c = 4
    **Output:** [[1,2,3,4]]
    

**Example 2:**

![](./images/lc_0566_reshape_the_matrix_img2.jpg)
    
    
    **Input:** mat = [[1,2],[3,4]], r = 2, c = 4
    **Output:** [[1,2],[3,4]]
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n <= 100`
  * `-1000 <= mat[i][j] <= 1000`
  * `1 <= r, c <= 300`

---

## ☕ Java Solutions

### 💡 Approach 1: Beats 100%✅| Beginner's Friendly | Highly Optimized | JAVA | C++ | Python | JS — [`Solution0566_ReshapeTheMatrix.java`](./Solution0566_ReshapeTheMatrix.java)

#### 📝 Explanation

**🧠 Intuition**

- The problem asks us to reshape a matrix while preserving the row-wise order of elements.
We can think of the matrix as a flattened 1D array and then fill a new matrix row by row using the elements from the flattened array.

**🚀 Approach**

1. Check if the reshape is possible: `r * c` must equal `m * n` (original number of elements).
2. Initialize a new matrix of size `r × c`.
3. Traverse the original matrix using nested loops.
4. Use a `count` variable to map the current element to the new reshaped matrix:
   - Row in reshaped = `count / c`
   - Column in reshaped = `count % c`
5. Increment `count` after placing each element.
6. Return the reshaped matrix.

**⏱ Complexity**

- **Time complexity:** $$O(m * n)$$ — we visit every element once.
- **Space complexity:** $$O(r * c)$$ — the new reshaped matrix.

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/reshape-the-matrix/solutions/7693007/)_

```java
import java.util.*;

public class Solution0566_ReshapeTheMatrix {
    public int[][] matrixReshape(int[][] mat, int r, int c) {
        int m = mat.length;
        int n = mat[0].length;

        if (m * n != r * c) return mat;

        int[][] reshaped = new int[r][c];
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                reshaped[count / c][count % c] = mat[i][j];
                count++;
            }
        }

        return reshaped;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0566_ReshapeTheMatrixTest.java`](../../../../../../test/java/leetcode/matrix/lc_0566_reshape_the_matrix/java/Solution0566_ReshapeTheMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
