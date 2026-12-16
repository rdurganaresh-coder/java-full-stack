<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #867 — Transpose Matrix

### *Matrices & Grids · Array, Matrix, Simulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#867** | 🟢 Easy | Array, Matrix, Simulation | [`Solution0867_TransposeMatrix_Approach1.java`](./Solution0867_TransposeMatrix_Approach1.java) · [`Solution0867_TransposeMatrix_Approach2.java`](./Solution0867_TransposeMatrix_Approach2.java) | [Open Problem](https://leetcode.com/problems/transpose-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a 2D integer array `matrix`, return _the**transpose** of_ `matrix`.

The **transpose** of a matrix is the matrix flipped over its main diagonal, switching the matrix's row and column indices.

![](./images/lc_0867_transpose_matrix_img1.png)

**Example 1:**
    
    
    **Input:** matrix = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** [[1,4,7],[2,5,8],[3,6,9]]
    

**Example 2:**
    
    
    **Input:** matrix = [[1,2,3],[4,5,6]]
    **Output:** [[1,4],[2,5],[3,6]]
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 1000`
  * `1 <= m * n <= 10^5`
  * `-10^9 <= matrix[i][j] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0867_TransposeMatrix_Approach1.java`](./Solution0867_TransposeMatrix_Approach1.java)

```java
import java.util.*;

public class Solution0867_TransposeMatrix_Approach1 {
    public int[][] transpose(int[][] A) {
        int R = A.length, C = A[0].length;
        int[][] ans = new int[C][R];
        for (int r = 0; r < R; ++r)
            for (int c = 0; c < C; ++c) {
                ans[c][r] = A[r][c];
            }
        return ans;
    }
}
```

### 💡 Approach 2: Clean ✅ | Simple ✨ | Beats 💯% | Easy to Understand 💡 | Efficient ⚡ — [`Solution0867_TransposeMatrix_Approach2.java`](./Solution0867_TransposeMatrix_Approach2.java)

#### 📝 Explanation

**Intuition**

This problem asks us to transpose a matrix, which means converting rows into columns and columns into rows. For a matrix of size m×n, the transposed result will be n×m. We need to create a new matrix with swapped dimensions and copy elements with their row and column indices flipped.

**Approach**

We'll use a dimension-swapped copy strategy:
1. **Dimension extraction**: Get original matrix dimensions (row × col)
2. **New matrix creation**: Allocate transposed matrix with dimensions (col × row)
3. **Index-swapped copying**: For each position (i,j) in result, copy from (j,i) in original
4. **Nested iteration**: Outer loop for new rows, inner loop for new columns
5. **Return transposed**: The new matrix represents the transpose

This approach creates a fresh matrix to avoid overwriting issues and handles non-square matrices correctly.

**Complexity**

- Time complexity: $$O(m \times n)$$
  Where m and n are the matrix dimensions, as we copy each element exactly once.

- Space complexity: $$O(m \times n)$$
  We create a new matrix to store the transposed result.

_Explanation source: [original post](https://leetcode.com/problems/transpose-matrix/solutions/7484801/)_

```java
import java.util.*;

public class Solution0867_TransposeMatrix_Approach2 {
    public int[][] transpose(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        int[][] trans = new int[col][row];

        for (int i = 0; i < col; i++) {
            for (int j = 0; j < row; j++) {
                trans[i][j] = matrix[j][i];
            }
        }

        return trans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0867_TransposeMatrix_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_0867_transpose_matrix/java/Solution0867_TransposeMatrix_Approach1Test.java)
- [`Solution0867_TransposeMatrix_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_0867_transpose_matrix/java/Solution0867_TransposeMatrix_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
