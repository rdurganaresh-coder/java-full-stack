<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #1632 — Rank Transform of a Matrix

### *Graphs & Shortest Path · Array, Union-Find, Graph Theory, Topological Sort, Sorting, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1632** | 🔴 Hard | Array, Union-Find, Graph Theory, Topological Sort, Sorting, Matrix | [`Solution1632_RankTransformOfAMatrix.java`](./Solution1632_RankTransformOfAMatrix.java) | [Open Problem](https://leetcode.com/problems/rank-transform-of-a-matrix/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `m x n` `matrix`, return _a new matrix_`answer` _where_`answer[row][col]`_is the_ _**rank** of _`matrix[row][col]`.

The **rank** is an **integer** that represents how large an element is compared to other elements. It is calculated using the following rules:

  * The rank is an integer starting from `1`.
  * If two elements `p` and `q` are in the **same row or column** , then: 
    * If `p < q` then `rank(p) < rank(q)`
    * If `p == q` then `rank(p) == rank(q)`
    * If `p > q` then `rank(p) > rank(q)`
  * The **rank** should be as **small** as possible.



The test cases are generated so that `answer` is unique under the given rules.

**Example 1:**

![](./images/lc_1632_rank_transform_of_a_matrix_img1.jpg)
    
    
    **Input:** matrix = [[1,2],[3,4]]
    **Output:** [[1,2],[2,3]]
    **Explanation:**
    The rank of matrix[0][0] is 1 because it is the smallest integer in its row and column.
    The rank of matrix[0][1] is 2 because matrix[0][1] > matrix[0][0] and matrix[0][0] is rank 1.
    The rank of matrix[1][0] is 2 because matrix[1][0] > matrix[0][0] and matrix[0][0] is rank 1.
    The rank of matrix[1][1] is 3 because matrix[1][1] > matrix[0][1], matrix[1][1] > matrix[1][0], and both matrix[0][1] and matrix[1][0] are rank 2.
    

**Example 2:**

![](./images/lc_1632_rank_transform_of_a_matrix_img2.jpg)
    
    
    **Input:** matrix = [[7,7],[7,7]]
    **Output:** [[1,1],[1,1]]
    

**Example 3:**

![](./images/lc_1632_rank_transform_of_a_matrix_img3.jpg)
    
    
    **Input:** matrix = [[20,-21,14],[-19,4,19],[22,-47,24],[-19,4,19]]
    **Output:** [[4,2,3],[1,3,4],[5,1,6],[1,3,4]]
    

**Constraints:**

  * `m == matrix.length`
  * `n == matrix[i].length`
  * `1 <= m, n <= 500`
  * `-10^9 <= matrix[row][col] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1632_RankTransformOfAMatrix.java`](./Solution1632_RankTransformOfAMatrix.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

Algorithm:
1. Build a map, where key is some number in a matrix and value is a list of cells that have this value.
2. For each value find all the graphs of connected cells(have the same row or column) and calculate their rank.
\t* \t The rank of the cell is the maximum rank in row or column it belongs to plus one.
\t* \t The rank of the graph of connected cells is the maximum rank among them.

_Explanation source: [original post](https://leetcode.com/problems/rank-transform-of-a-matrix/solutions/909962/)_

```java
import java.util.*;

public class Solution1632_RankTransformOfAMatrix {
    public int[][] matrixRankTransform(int[][] matrix) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1632_RankTransformOfAMatrixTest.java`](../../../../../../test/java/leetcode/graphs/lc_1632_rank_transform_of_a_matrix/java/Solution1632_RankTransformOfAMatrixTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
