<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #576 — Out of Boundary Paths

### *Dynamic Programming · Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#576** | 🟡 Medium | Dynamic Programming | [`Solution0576_OutOfBoundaryPaths_Approach1.java`](./Solution0576_OutOfBoundaryPaths_Approach1.java) · [`Solution0576_OutOfBoundaryPaths_Approach2.java`](./Solution0576_OutOfBoundaryPaths_Approach2.java) · [`Solution0576_OutOfBoundaryPaths_Approach3.java`](./Solution0576_OutOfBoundaryPaths_Approach3.java) | [Open Problem](https://leetcode.com/problems/out-of-boundary-paths/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

There is an `m x n` grid with a ball. The ball is initially at the position `[startRow, startColumn]`. You are allowed to move the ball to one of the four adjacent cells in the grid (possibly out of the grid crossing the grid boundary). You can apply **at most** `maxMove` moves to the ball.

Given the five integers `m`, `n`, `maxMove`, `startRow`, `startColumn`, return the number of paths to move the ball out of the grid boundary. Since the answer can be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](./images/lc_0576_out_of_boundary_paths_img1.png)
    
    
    **Input:** m = 2, n = 2, maxMove = 2, startRow = 0, startColumn = 0
    **Output:** 6
    

**Example 2:**

![](./images/lc_0576_out_of_boundary_paths_img2.png)
    
    
    **Input:** m = 1, n = 3, maxMove = 3, startRow = 0, startColumn = 1
    **Output:** 12
    

**Constraints:**

  * `1 <= m, n <= 50`
  * `0 <= maxMove <= 50`
  * `0 <= startRow < m`
  * `0 <= startColumn < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0576_OutOfBoundaryPaths_Approach1.java`](./Solution0576_OutOfBoundaryPaths_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**PLEASE UPVOTE IF IT HELPED\r**

\r
---\r
\r
\r
---\r
**Approaches\r**

(Also explained in the code)\r
\r
1. **Initialization:**\r
\r
    - Initialize a 2D vector `dp` of size m x n to represent the number of ways to reach each cell.\r
    - Set the starting cell `(x, y)` to 1, as there is one way to reach it initially.\r
1. **Counting Paths:**\r
\r
    - Use a nested loop to iterate over the number of moves from 1 to N.\r
    - For each cell `(i, j)` in the grid:\r
        - If `(i, j)` is on the boundary, increment the `count` by the value of `dp[i][j]`. This accounts for paths going out of the grid.\r
        - Update `temp[i][j]` based on the sum of the ways to reach the adjacent cells in the previous state (`dp`).\r
        - Use modulo M to avoid integer overflow.\r
1. **Updating State:**\r
\r
    - Update the `dp` vector with the values from the `temp` vector for the next iteration.\r
1. **Return Result:**\r
\r
    - Return the final count, representing the total number of paths that lead out of the grid after N moves.\r
\r
\r
**Complexity\r**

- Time complexity:\r
   $$O(Nmn)$$\r
*(dp array with dimensions m\xD7nm \\times nm\xD7n NNN times)*\r
\r
- Space complexity:\r
   $$O(mn)$$\r
*(dp and temptemptemp array of size m\xD7nm \\times nm\xD7n are used.)*\r
    \r
\r
\r
**Code\r**

\r
\r
\r
\r
---\r
\r
\r
\r
**PLEASE UPVOTE IF IT HELPED\r**

\r
---\r
---\r
\r
\r
---

_Explanation source: [original post](https://leetcode.com/problems/out-of-boundary-paths/solutions/4626756/)_

```java
import java.util.*;

public class Solution0576_OutOfBoundaryPaths_Approach1 {
  public int findPaths(int m, int n, int N, int i, int j) {
    if (i == m || j == n || i < 0 || j < 0) return 1;
    if (N == 0) return 0;
    return findPaths(m, n, N - 1, i - 1, j)
        + findPaths(m, n, N - 1, i + 1, j)
        + findPaths(m, n, N - 1, i, j - 1)
        + findPaths(m, n, N - 1, i, j + 1);
  }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0576_OutOfBoundaryPaths_Approach2.java`](./Solution0576_OutOfBoundaryPaths_Approach2.java)

```java
import java.util.*;

public class Solution0576_OutOfBoundaryPaths_Approach2 {
  int M = 1000000007;

  public int findPaths(int m, int n, int N, int i, int j) {
    int[][][] memo = new int[m][n][N + 1];
    for (int[][] l : memo) for (int[] sl : l) Arrays.fill(sl, -1);
    return findPaths(m, n, N, i, j, memo);
  }

  public int findPaths(int m, int n, int N, int i, int j, int[][][] memo) {
    if (i == m || j == n || i < 0 || j < 0) return 1;
    if (N == 0) return 0;
    if (memo[i][j][N] >= 0) return memo[i][j][N];
    memo[i][j][N] = (
        (findPaths(m, n, N - 1, i - 1, j, memo) + findPaths(m, n, N - 1, i + 1, j, memo)) % M +
        (findPaths(m, n, N - 1, i, j - 1, memo) + findPaths(m, n, N - 1, i, j + 1, memo)) % M
    ) % M;
    return memo[i][j][N];
  }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0576_OutOfBoundaryPaths_Approach3.java`](./Solution0576_OutOfBoundaryPaths_Approach3.java)

```java
import java.util.*;

public class Solution0576_OutOfBoundaryPaths_Approach3 {
  public int findPaths(int m, int n, int N, int x, int y) {
    int M = 1000000000 + 7;
    int dp[][] = new int[m][n];
    dp[x][y] = 1;
    int count = 0;
    for (int moves = 1; moves <= N; moves++) {
      int[][] temp = new int[m][n];
      for (int i = 0; i < m; i++) {
        for (int j = 0; j < n; j++) {
          if (i == m - 1) count = (count + dp[i][j]) % M;
          if (j == n - 1) count = (count + dp[i][j]) % M;
          if (i == 0) count = (count + dp[i][j]) % M;
          if (j == 0) count = (count + dp[i][j]) % M;
          temp[i][j] = (
              ((i > 0 ? dp[i - 1][j] : 0) + (i < m - 1 ? dp[i + 1][j] : 0)) % M +
              ((j > 0 ? dp[i][j - 1] : 0) + (j < n - 1 ? dp[i][j + 1] : 0)) % M
          ) % M;
        }
      }
      dp = temp;
    }
    return count;
  }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0576_OutOfBoundaryPaths_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0576_out_of_boundary_paths/java/Solution0576_OutOfBoundaryPaths_Approach1Test.java)
- [`Solution0576_OutOfBoundaryPaths_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0576_out_of_boundary_paths/java/Solution0576_OutOfBoundaryPaths_Approach2Test.java)
- [`Solution0576_OutOfBoundaryPaths_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0576_out_of_boundary_paths/java/Solution0576_OutOfBoundaryPaths_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
