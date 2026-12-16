<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2556 — Disconnect Path in a Binary Matrix by at Most One Flip

### *Dynamic Programming · Array, Dynamic Programming, Depth-First Search, Breadth-First Search, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2556** | 🟡 Medium | Array, Dynamic Programming, Depth-First Search, Breadth-First Search, Matrix | [`Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlip.java`](./Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlip.java) | [Open Problem](https://leetcode.com/problems/disconnect-path-in-a-binary-matrix-by-at-most-one-flip/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `m x n` **binary** matrix `grid`. You can move from a cell `(row, col)` to any of the cells `(row + 1, col)` or `(row, col + 1)` that has the value `1`. The matrix is **disconnected** if there is no path from `(0, 0)` to `(m - 1, n - 1)`.

You can flip the value of **at most one** (possibly none) cell. You **cannot flip** the cells `(0, 0)` and `(m - 1, n - 1)`.

Return `true` _if it is possible to make the matrix disconnect or_`false` _otherwise_.

**Note** that flipping a cell changes its value from `0` to `1` or from `1` to `0`.

**Example 1:**

![](./images/lc_2556_disconnect_path_in_a_binary_matrix_by_at_most_one_flip_img1.png)
    
    
    **Input:** grid = [[1,1,1],[1,0,0],[1,1,1]]
    **Output:** true
    **Explanation:** We can change the cell shown in the diagram above. There is no path from (0, 0) to (2, 2) in the resulting grid.
    

**Example 2:**

![](./images/lc_2556_disconnect_path_in_a_binary_matrix_by_at_most_one_flip_img2.png)
    
    
    **Input:** grid = [[1,1,1],[1,0,1],[1,1,1]]
    **Output:** false
    **Explanation:** It is not possible to change at most one cell such that there is not path from (0, 0) to (2, 2).
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 1000`
  * `1 <= m * n <= 10^5`
  * `grid[i][j]` is either `0` or `1`.
  * `grid[0][0] == grid[m - 1][n - 1] == 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlip.java`](./Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlip.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Approach**

As only single cell flip checking is required..we can do two pass dfs() and check if there exists more than one path from (0,0) to (m-1,n-1)

> **Note: Not finding more than one path in single dfs()...consider there is a critical cell and thr exists two paths from that critical cell..hence doing two-pass to keep code clean...**

**Edit: Critical cell example:**
I/p:
[1,1,1,0,0]
[1,0,1,0,0]
[1,1,1,1,1]
[0,0,1,1,1]
[0,0,1,1,1]

here critical cell is **(2,2)**

As you can see there exists many paths from (2,2)
E.x:
1) (0,0)...(2,2) (3,2)... (m-1,n-1)
2) (0,0)...(2,2) (2,3)...(m-1,n-1)
and so on... so if all paths possible are only through this critical cell then our answer will be true...

Here O/p should be: True

**Complexity**

- Time complexity:
O(n)

- Space complexity:
Recursion Auxiliary Space

//code updated

_Explanation source: [original post](https://leetcode.com/problems/disconnect-path-in-a-binary-matrix-by-at-most-one-flip/solutions/3141541/)_

```java
import java.util.*;

public class Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlip {
    public boolean isPossibleToCutPath(int[][] grid) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlipTest.java`](../../../../../../test/java/leetcode/dp/lc_2556_disconnect_path_in_a_binary_matrix_by_at_most_one_flip/java/Solution2556_DisconnectPathInABinaryMatrixByAtMostOneFlipTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
