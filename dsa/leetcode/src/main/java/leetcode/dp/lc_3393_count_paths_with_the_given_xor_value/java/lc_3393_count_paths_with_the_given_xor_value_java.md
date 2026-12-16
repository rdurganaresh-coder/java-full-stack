<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3393 — Count Paths With the Given XOR Value

### *Dynamic Programming · Array, Dynamic Programming, Bit Manipulation, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3393** | 🟡 Medium | Array, Dynamic Programming, Bit Manipulation, Matrix | [`Solution3393_CountPathsWithTheGivenXorValue_Approach1.java`](./Solution3393_CountPathsWithTheGivenXorValue_Approach1.java) · [`Solution3393_CountPathsWithTheGivenXorValue_Approach2.java`](./Solution3393_CountPathsWithTheGivenXorValue_Approach2.java) · [`Solution3393_CountPathsWithTheGivenXorValue_Approach3.java`](./Solution3393_CountPathsWithTheGivenXorValue_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-paths-with-the-given-xor-value/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a 2D integer array `grid` with size `m x n`. You are also given an integer `k`.

Your task is to calculate the number of paths you can take from the top-left cell `(0, 0)` to the bottom-right cell `(m - 1, n - 1)` satisfying the following **constraints** :

  * You can either move to the right or down. Formally, from the cell `(i, j)` you may move to the cell `(i, j + 1)` or to the cell `(i + 1, j)` if the target cell _exists_.
  * The `XOR` of all the numbers on the path must be **equal** to `k`.



Return the total number of such paths.

Since the answer can be very large, return the result **modulo** `10^9 + 7`.

**Example 1:**

**Input:** grid = [[2, 1, 5], [7, 10, 0], [12, 6, 4]], k = 11

**Output:** 3

**Explanation:**

The 3 paths are:

  * `(0, 0) → (1, 0) → (2, 0) → (2, 1) → (2, 2)`
  * `(0, 0) → (1, 0) → (1, 1) → (1, 2) → (2, 2)`
  * `(0, 0) → (0, 1) → (1, 1) → (2, 1) → (2, 2)`



**Example 2:**

**Input:** grid = [[1, 3, 3, 3], [0, 3, 3, 2], [3, 0, 1, 1]], k = 2

**Output:** 5

**Explanation:**

The 5 paths are:

  * `(0, 0) → (1, 0) → (2, 0) → (2, 1) → (2, 2) → (2, 3)`
  * `(0, 0) → (1, 0) → (1, 1) → (2, 1) → (2, 2) → (2, 3)`
  * `(0, 0) → (1, 0) → (1, 1) → (1, 2) → (1, 3) → (2, 3)`
  * `(0, 0) → (0, 1) → (1, 1) → (1, 2) → (2, 2) → (2, 3)`
  * `(0, 0) → (0, 1) → (0, 2) → (1, 2) → (2, 2) → (2, 3)`



**Example 3:**

**Input:** grid = [[1, 1, 1, 2], [3, 0, 3, 2], [3, 0, 2, 2]], k = 10

**Output:** 0

**Constraints:**

  * `1 <= m == grid.length <= 300`
  * `1 <= n == grid[r].length <= 300`
  * `0 <= grid[r][c] < 16`
  * `0 <= k < 16`

---

## ☕ Java Solutions

### 💡 Approach 1: DP || O(m) Space — [`Solution3393_CountPathsWithTheGivenXorValue_Approach1.java`](./Solution3393_CountPathsWithTheGivenXorValue_Approach1.java)

#### 📝 Explanation

**Approach**

- From each cell `(i, j)`, you can either move right or down to explore paths to the destination.
- `curr` tracks the XOR value accumulated so far along the path.
- At each step, XOR the current grid value with `curr`.
- If `(i, j) = (n-1, m-1)` Bottom Right cell Reached, check if the accumulated XOR (curr) equals `k`. Return 1 if it matches k (valid path), 0 otherwise.

- Calculate paths by moving:
Right: `f(i, j + 1, curr)`
Down: `f(i + 1, j, curr)`
- Sum the results from both directions to get the total number of valid paths from `(i, j)`.
- Call `f(0, 0, 0)` [valid path from (0, 0) with xor = 0]

**Complexity**

- Time complexity: $$O(n*m*16) = O(n * m) $$

- Space complexity: $$O(n*m*16) = O(n * m)$$

**Bottom Up**

**Space Optimized**

_Explanation source: [original post](https://leetcode.com/problems/count-paths-with-the-given-xor-value/solutions/6171181/)_

```java
import java.util.*;

public class Solution3393_CountPathsWithTheGivenXorValue_Approach1 {
    int mod = 1_000_000_007;
    int[][] grid;
    int k, n, m;
    int[][][] dp;

    public int f(int i, int j, int curr) {
        if (i >= n || j >= m) return 0;
        
        curr ^= grid[i][j];
        
        if (i == n - 1 && j == m - 1) {
            return curr == k ? 1 : 0;
        }
        
        if (dp[i][j][curr] != -1) return dp[i][j][curr];
        
        int right = f(i, j + 1, curr) % mod;
        int down = f(i + 1, j, curr) % mod;
        
        dp[i][j][curr] = (right + down) % mod;
        return dp[i][j][curr];
    }

    public int countPathsWithXorValue(int[][] grid, int k) {
        this.grid = grid;
        this.k = k;
        n = grid.length;
        m = grid[0].length;
        
        dp = new int[n][m][20];
        for (int[][] layer : dp) {
            for (int[] row : layer) {
                java.util.Arrays.fill(row, -1);
            }
        }
        
        return f(0, 0, 0);
    }
}
```

### 💡 Approach 2: [Python3/C++/Java/Go] DP - Detailed Explanation — [`Solution3393_CountPathsWithTheGivenXorValue_Approach2.java`](./Solution3393_CountPathsWithTheGivenXorValue_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
- Count something which is large that has to use MOD -> DP

**Approach**

<!-- Describe your approach to solving the problem. -->
- The code uses a recursive **Depth-First Search (DFS)** approach combined with memoization (a form of dynamic programming) to solve this problem efficiently.

**`countPathsWithXorValue(grid, k)` function**

*   **Purpose:** This is the main function that initiates the path counting process.
*   **Parameters:**
    *   `grid: List[List[int]]`: The 2D grid of integers.
    *   `k: int`: The target XOR sum.
*   **`m, n = len(grid), len(grid[0])`:** Calculates the dimensions of the grid (`m` rows, `n` columns).
*   **`MOD = 10 ** 9 + 7`:** Defines a constant for modulo operation to prevent integer overflow.
*   **`@cache`:** A Python decorator that automatically memoizes the `dfs` function.
*   **`return dfs(0, 0, 0)`:** Starts the recursive `dfs` function from the top-left cell `(0, 0)` with an initial XOR sum of `0`.

**`dfs(row, col, current_xor)` function**

*   **Purpose:** Recursively explores all possible paths using DFS.
*   **Parameters:**
    *   `row: int`: The current row index.
    *   `col: int`: The current column index.
    *   `current_xor: int`: The XOR sum of the path up to the current cell.
*   **Base Case:**
    *   **`if row == m - 1 and col == n - 1:`** Checks if the current cell is the destination (bottom-right cell).
    *   **`return 1 if (current_xor ^ grid[row][col]) == k else 0`:**
        *   Calculates the final XOR sum (including the destination cell's value).
        *   Returns `1` if the XOR sum equals `k` (valid path), `0` otherwise.
*   **Recursive Steps:**
    *   **`paths = 0`:** Initializes `paths` to count valid paths from the current cell.
    *   **`if row + 1 < m:`** Checks if a downward move is possible.
        *   **`paths = (paths + dfs(row + 1, col, current_xor ^ grid[row][col])) % MOD`:**
            *   Recursively calls `dfs` for the cell below.
            *   Updates `current_xor` by XORing with the current cell's value.
            *   Adds the result (from the recursive call) to `paths`.
            *   Applies modulo `% MOD`.
    *   **`if col + 1 < n:`** Checks if a rightward move is possible.
        *   **`paths = (paths + dfs(row, col + 1, current_xor ^ grid[row][col])) % MOD`:**
            *   Recursively calls `dfs` for the cell to the right.
            *   Updates `current_xor`.
            *   Adds the result to `paths`.
            *   Applies modulo `% MOD`.
    *   **`return paths`:** Returns the total count of valid paths from the current cell.

**Memoization with `@cache`**

*   The `@cache` decorator automatically handles memoization for the `dfs` function.
*   **Caching:** It stores the results of `dfs` calls in an internal cache (usually a dictionary).
*   **Key:** The key for the cache is a tuple of the function arguments: `(row, col, current_xor)`.
*   **Value:** The value is the return value of `dfs` (the number of paths).
*   **Lookup:** Before executing `dfs`, `@cache` checks if the result for the given arguments is already in the cache. If it is, the cached result is returned directly, avoiding recomputation.

**Complexity**

- Time complexity: $$O(m * n * k)$$, where `m` is the number of rows, `n` is the number of columns, and `k` is the maximum possible XOR value. Due to memoization, each unique state `(row, col, current_xor)` is computed at most once. The maximum value of `current_xor` is limited by `k`.
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(m * n * k)$$ for the memoization table (the cache used by `@cache`).

<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/count-paths-with-the-given-xor-value/solutions/6171481/)_

```java
import java.util.*;

public class Solution3393_CountPathsWithTheGivenXorValue_Approach2 {
    private int m, n, MOD = 1000000007;

    public int countPathsWithXorValue(int[][] grid, int k) {
        m = grid.length;
        n = grid[0].length;
        int max_xor = 1 << 7;
        
        int[][][] dp = new int[m][n][max_xor];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                for (int x = 0; x < max_xor; x++) {
                    dp[i][j][x] = -1;
                }
            }
        }
        return dfs(0, 0, 0, grid, k, dp);
    }

    private int dfs(int row, int col, int current_xor, int[][] grid, int k, int[][][] dp) {
        current_xor ^= grid[row][col];
        if (row == m - 1 && col == n - 1) {
            return (current_xor == k) ? 1 : 0;
        }

        if (dp[row][col][current_xor] != -1) {
            return dp[row][col][current_xor];
        }

        int paths = 0;
        if (row + 1 < m) {
            paths = (paths + dfs(row + 1, col, current_xor, grid, k, dp)) % MOD;
        }
        if (col + 1 < n) {
            paths = (paths + dfs(row, col + 1, current_xor, grid, k, dp)) % MOD;
        }

        dp[row][col][current_xor] = paths;
        return paths;
    }
}
```

### 💡 Approach 3: Easy DP Bottom-UP with intuition for similar problems  ️‍🔥 — [`Solution3393_CountPathsWithTheGivenXorValue_Approach3.java`](./Solution3393_CountPathsWithTheGivenXorValue_Approach3.java)

#### 📝 Explanation

**Solution and Intuition**

When seeing a grid problem where we need to traverse from the top-left to the bottom-right, we can think of using dynamic programming. In this case, we can use a 3D dynamic programming array to store the number of paths that reach each cell with a specific XOR value. So for each cell we identify for each XOR value, the number of paths that reach that cell with that XOR value.

The tricky part here is that we need to consider each cell's XOR value, but one hint for this are the constraints, especially `0 <= grid[r][c] < 16`.

**Complexity**

Time Complexity: $$O(n^2)$$
Space Complexity: $$O(n^2)$$
The space complexity is $$O(n^2)$$ because we have a 3D array of size $$n \times n \times 16$$.

_Explanation source: [original post](https://leetcode.com/problems/count-paths-with-the-given-xor-value/solutions/6171213/)_

```java
import java.util.*;

public class Solution3393_CountPathsWithTheGivenXorValue_Approach3 {
    private static final int MOD = 1000000007;
    
    public int countPathsWithXorValue(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int[][][] dp = new int[m][n][16];
        dp[0][0][grid[0][0]] = 1;
        
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (i > 0) {
                    for (int prevXor = 0; prevXor < 16; prevXor++) {
                        int count = dp[i - 1][j][prevXor];
                        if (count != 0) {
                            int newXor = prevXor ^ grid[i][j];
                            dp[i][j][newXor] = (int)((dp[i][j][newXor] + (long)count) % MOD);
                        }
                    }
                }
                if (j > 0) {
                    for (int prevXor = 0; prevXor < 16; prevXor++) {
                        int count = dp[i][j - 1][prevXor];
                        if (count != 0) {
                            int newXor = prevXor ^ grid[i][j];
                            dp[i][j][newXor] = (int)((dp[i][j][newXor] + (long)count) % MOD);
                        }
                    }
                }
            }
        }
        return dp[m - 1][n - 1][k] % MOD;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3393_CountPathsWithTheGivenXorValue_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_3393_count_paths_with_the_given_xor_value/java/Solution3393_CountPathsWithTheGivenXorValue_Approach1Test.java)
- [`Solution3393_CountPathsWithTheGivenXorValue_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_3393_count_paths_with_the_given_xor_value/java/Solution3393_CountPathsWithTheGivenXorValue_Approach2Test.java)
- [`Solution3393_CountPathsWithTheGivenXorValue_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_3393_count_paths_with_the_given_xor_value/java/Solution3393_CountPathsWithTheGivenXorValue_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
