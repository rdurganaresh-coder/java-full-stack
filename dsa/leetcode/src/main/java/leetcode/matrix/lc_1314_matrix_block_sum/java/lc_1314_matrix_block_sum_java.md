<a id="top"></a>

[← Back to Matrices & Grids](../../README.md)

<div align="center">

# 🧩 #1314 — Matrix Block Sum

### *Matrices & Grids · Array, Matrix, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1314** | 🟡 Medium | Array, Matrix, Prefix Sum | [`Solution1314_MatrixBlockSum.java`](./Solution1314_MatrixBlockSum.java) | [Open Problem](https://leetcode.com/problems/matrix-block-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `m x n` matrix `mat` and an integer `k`, return _a matrix_ `answer` _where each_ `answer[i][j]` _is the sum of all elements_ `mat[r][c]` _for_ :

  * `i - k <= r <= i + k,`
  * `j - k <= c <= j + k`, and
  * `(r, c)` is a valid position in the matrix.



**Example 1:**
    
    
    **Input:** mat = [[1,2,3],[4,5,6],[7,8,9]], k = 1
    **Output:** [[12,21,16],[27,45,33],[24,39,28]]
    

**Example 2:**
    
    
    **Input:** mat = [[1,2,3],[4,5,6],[7,8,9]], k = 2
    **Output:** [[45,45,45],[45,45,45],[45,45,45]]
    

**Constraints:**

  * `m == mat.length`
  * `n == mat[i].length`
  * `1 <= m, n, k <= 100`
  * `1 <= mat[i][j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: EASY SOLUTION — [`Solution1314_MatrixBlockSum.java`](./Solution1314_MatrixBlockSum.java)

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

_Explanation source: [original post](https://leetcode.com/problems/matrix-block-sum/solutions/7617453/)_

```java
import java.util.*;

public class Solution1314_MatrixBlockSum {
    public int[][] matrixBlockSum(int[][] mat, int k) {
       int[][] arr= new int[mat.length][mat[0].length];
       for(int i=0;i<mat.length;i++)
       {
        for(int j=0;j<mat[0].length;j++)
        {
            int sum=0;
            for(int r=Math.max(0,i-k);r<=i+k && r<mat.length;r++)
            {
                for(int c=Math.max(j-k,0);c<=j+k && c<mat[0].length;c++)
                {
                    sum= sum + mat[r][c];
                }
            }
            arr[i][j] = sum;
        }
       }
       return arr; 
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1314_MatrixBlockSumTest.java`](../../../../../../test/java/leetcode/matrix/lc_1314_matrix_block_sum/java/Solution1314_MatrixBlockSumTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
