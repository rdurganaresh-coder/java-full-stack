<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1572 — Matrix Diagonal Sum

### *Matrices & Grids · Array, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1572** | 🟢 Easy | Array, Matrix | [`Solution1572_MatrixDiagonalSum_Approach1.java`](./Solution1572_MatrixDiagonalSum_Approach1.java) · [`Solution1572_MatrixDiagonalSum_Approach2.java`](./Solution1572_MatrixDiagonalSum_Approach2.java) | [Open Problem](https://leetcode.com/problems/matrix-diagonal-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a square matrix `mat`, return the sum of the matrix diagonals.

Only include the sum of all the elements on the primary diagonal and all the elements on the secondary diagonal that are not part of the primary diagonal.

**Example 1:**

![](./images/lc_1572_matrix_diagonal_sum_img1.png)
    
    
    **Input:** mat = [[**1** ,2,**3**],
                  [4,**5** ,6],
                  [**7** ,8,**9**]]
    **Output:** 25
    **Explanation:** Diagonals sum: 1 + 5 + 9 + 3 + 7 = 25
    Notice that element mat[1][1] = 5 is counted only once.
    

**Example 2:**
    
    
    **Input:** mat = [[**1** ,1,1,**1**],
                  [1,**1** ,**1** ,1],
                  [1,**1** ,**1** ,1],
                  [**1** ,1,1,**1**]]
    **Output:** 8
    

**Example 3:**
    
    
    **Input:** mat = [[**5**]]
    **Output:** 5
    

**Constraints:**

  * `n == mat.length == mat[i].length`
  * `1 <= n <= 100`
  * `1 <= mat[i][j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1572_MatrixDiagonalSum_Approach1.java`](./Solution1572_MatrixDiagonalSum_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

O(n) by iteration

[\u4E2D\u6587\u8A73\u89E3 \u89E3\u984C\u6587\u7AE0](https://vocus.cc/article/6559d622fd89780001a1f96c)

---

**Implementation**:

**Python**:

---

**Java**:

---

**Javascript**:

---

**Golang**:

---

**C++**:

_Explanation source: [original post](https://leetcode.com/problems/matrix-diagonal-sum/solutions/837795/)_

```java
import java.util.*;

public class Solution1572_MatrixDiagonalSum_Approach1 {
    public int diagonalSum(int[][] mat) {
        int n = mat.length;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            // Add elements from primary diagonal.
            ans += mat[i][i];
            // Add elements from secondary diagonal.
            ans += mat[n - 1 - i][i];
        }
        // If n is odd, subtract the middle element as its added twice.
        if (n % 2 != 0) {
            ans -= mat[n / 2][n / 2];
        }

        return ans;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution1572_MatrixDiagonalSum_Approach2.java`](./Solution1572_MatrixDiagonalSum_Approach2.java)

```java
import java.util.*;

public class Solution1572_MatrixDiagonalSum_Approach2 {
    public int diagonalSum(int[][] mat) {
        int res = 0;
        int n = mat.length;

        for (int i = 0; i < n; i++) {
            res += mat[i][i];
            res += mat[i][n - 1 - i];
        }

        return res - (n % 2 == 1 ? mat[n / 2][n / 2] : 0);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1572_MatrixDiagonalSum_Approach1Test.java`](../../../../../../test/java/leetcode/matrix/lc_1572_matrix_diagonal_sum/java/Solution1572_MatrixDiagonalSum_Approach1Test.java)
- [`Solution1572_MatrixDiagonalSum_Approach2Test.java`](../../../../../../test/java/leetcode/matrix/lc_1572_matrix_diagonal_sum/java/Solution1572_MatrixDiagonalSum_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
