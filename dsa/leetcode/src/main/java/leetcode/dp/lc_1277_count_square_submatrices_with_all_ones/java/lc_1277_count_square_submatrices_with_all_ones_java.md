<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1277 — Count Square Submatrices with All Ones

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1277** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach1.java`](./Solution1277_CountSquareSubmatricesWithAllOnes_Approach1.java) · [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach2.java`](./Solution1277_CountSquareSubmatricesWithAllOnes_Approach2.java) · [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach3.java`](./Solution1277_CountSquareSubmatricesWithAllOnes_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-square-submatrices-with-all-ones/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given a `m * n` matrix of ones and zeros, return how many **square** submatrices have all ones.

**Example 1:**
    
    
    **Input:** matrix =
    [
      [0,1,1,1],
      [1,1,1,1],
      [0,1,1,1]
    ]
    **Output:** 15
    **Explanation:** 
    There are **10** squares of side 1.
    There are **4** squares of side 2.
    There is  **1** square of side 3.
    Total number of squares = 10 + 4 + 1 = **15**.
    

**Example 2:**
    
    
    **Input:** matrix = 
    [
      [1,0,1],
      [1,1,0],
      [1,1,0]
    ]
    **Output:** 7
    **Explanation:** 
    There are **6** squares of side 1.  
    There is **1** square of side 2. 
    Total number of squares = 6 + 1 = **7**.
    

**Constraints:**

  * `1 <= arr.length <= 300`
  * `1 <= arr[0].length <= 300`
  * `0 <= arr[i][j] <= 1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach1.java`](./Solution1277_CountSquareSubmatricesWithAllOnes_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem asks us to count all square submatrices filled with 1s.
A key observation is that if we know the largest square ending at a particular cell (i, j), then we can use that to build larger squares.

- If matrix[i][j] == 0, no square can end at this cell.
- If matrix[i][j] == 1, the largest square ending at (i, j) depends on its top (i-1,j), left (i,j-1), and top-left (i-1,j-1) neighbors.
- Intuitively, the current cell contributes a square of size 1 + min(top, left, top-left).
- By summing up all such values, we get the total number of square submatrices.

This transforms the problem into a dynamic programming approach where each cell tells us how many squares of different sizes end at that position.
**Approach**

<!-- Describe your approach to solving the problem. -->
We use dynamic programming (DP) directly on the input matrix.

1. DP Definition
- Let A[i][j] represent the size of the largest square submatrix with bottom-right corner at (i, j).

2. Transition
- If A[i][j] == 0, then no square ends here.
- If A[i][j] == 1 and both i > 0 and j > 0, we update it as:
A[i][j] = min(A[i-1][j], A[i][j-1], A[i-1][j-1]) + 1
This ensures that (i, j) extends the smallest square possible among its top, left, and top-left neighbors.

3. Counting Squares
- Each A[i][j] value contributes to the total number of squares, because it represents all possible squares ending at (i, j) (e.g., a value 3 means squares of side 1, 2, and 3 end here).
- So, we accumulate the sum of all updated values in A[i][j].

4. Result
- The final answer is the total sum of all values in the matrix after processing.
**Complexity**

- Time complexity: O (M∗N)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O (1)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-square-submatrices-with-all-ones/solutions/7101452/)_

```java
import java.util.*;

public class Solution1277_CountSquareSubmatricesWithAllOnes_Approach1 {

    public int countSquares(int[][] matrix) {
        int row = matrix.length, col = matrix[0].length;
        int[][] dp = new int[row + 1][col + 1];
        int ans = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (matrix[i][j] == 1) {
                    dp[i + 1][j + 1] =
                        Math.min(
                            Math.min(dp[i][j + 1], dp[i + 1][j]),
                            dp[i][j]
                        ) +
                        1;
                    ans += dp[i + 1][j + 1];
                }
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach2.java`](./Solution1277_CountSquareSubmatricesWithAllOnes_Approach2.java)

```java
import java.util.*;

public class Solution1277_CountSquareSubmatricesWithAllOnes_Approach2 {

    public int solve(int i, int j, int[][] grid, int[][] dp) {
        // If the cell lies outside the grid, return 0.
        if (i >= grid.length || j >= grid[0].length) {
            return 0;
        }
        if (grid[i][j] == 0) {
            return 0;
        }

        // If we have already visited this cell, return the memoized value.
        if (dp[i][j] != -1) {
            return dp[i][j];
        }

        // Find the answer for the cell to the right of the current cell.
        int right = solve(i, j + 1, grid, dp);
        // Find the answer for the cell to the diagonal of the current cell.
        int diagonal = solve(i + 1, j + 1, grid, dp);
        // Find the answer for the cell below the current cell.
        int below = solve(i + 1, j, grid, dp);

        return dp[i][j] = 1 + Math.min(right, Math.min(diagonal, below));
    }

    public int countSquares(int[][] grid) {
        int ans = 0;
        int[][] dp = new int[grid.length][grid[0].length];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                Arrays.fill(dp[i], -1);
            }
        }
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                ans += solve(i, j, grid, dp);
            }
        }

        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach3.java`](./Solution1277_CountSquareSubmatricesWithAllOnes_Approach3.java)

```java
import java.util.*;

public class Solution1277_CountSquareSubmatricesWithAllOnes_Approach3 {

    public int countSquares(int[][] matrix) {
        int row = matrix.length, col = matrix[0].length, result = 0, prev = 0;
        int[] dp = new int[col + 1];

        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= col; j++) {
                if (matrix[i - 1][j - 1] == 1) {
                    int temp = dp[j];
                    dp[j] = 1 + Math.min(prev, Math.min(dp[j - 1], dp[j]));
                    prev = temp;
                    result += dp[j];
                } else {
                    dp[j] = 0;
                }
            }
        }
        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1277_count_square_submatrices_with_all_ones/java/Solution1277_CountSquareSubmatricesWithAllOnes_Approach1Test.java)
- [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1277_count_square_submatrices_with_all_ones/java/Solution1277_CountSquareSubmatricesWithAllOnes_Approach2Test.java)
- [`Solution1277_CountSquareSubmatricesWithAllOnes_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1277_count_square_submatrices_with_all_ones/java/Solution1277_CountSquareSubmatricesWithAllOnes_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
