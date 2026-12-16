<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1289 — Minimum Falling Path Sum II

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1289** | 🔴 Hard | Array, Dynamic Programming, Matrix | [`Solution1289_MinimumFallingPathSumIi_Approach1.java`](./Solution1289_MinimumFallingPathSumIi_Approach1.java) · [`Solution1289_MinimumFallingPathSumIi_Approach2.java`](./Solution1289_MinimumFallingPathSumIi_Approach2.java) · [`Solution1289_MinimumFallingPathSumIi_Approach3.java`](./Solution1289_MinimumFallingPathSumIi_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-falling-path-sum-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `n x n` integer matrix `grid`, return _the minimum sum of a**falling path with non-zero shifts**_.

A **falling path with non-zero shifts** is a choice of exactly one element from each row of `grid` such that no two elements chosen in adjacent rows are in the same column.

**Example 1:**

![](./images/lc_1289_minimum_falling_path_sum_ii_img1.jpg)
    
    
    **Input:** grid = [[1,2,3],[4,5,6],[7,8,9]]
    **Output:** 13
    **Explanation:** 
    The possible falling paths are:
    [1,5,9], [1,5,7], [1,6,7], [1,6,8],
    [2,4,8], [2,4,9], [2,6,7], [2,6,8],
    [3,4,8], [3,4,9], [3,5,7], [3,5,9]
    The falling path with the smallest sum is [1,5,7], so the answer is 13.
    

**Example 2:**
    
    
    **Input:** grid = [[7]]
    **Output:** 7
    

**Constraints:**

  * `n == grid.length == grid[i].length`
  * `1 <= n <= 200`
  * `-99 <= grid[i][j] <= 99`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1289_MinimumFallingPathSumIi_Approach1.java`](./Solution1289_MinimumFallingPathSumIi_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

The code employs dynamic programming to find the minimum sum of a falling path with non-zero shifts, iteratively updating the minimum sum for each cell by considering all possible paths from the previous row while avoiding stepping on the same column twice consecutively.

**Approach**

Let\'s break down the code step by step, Jiraiya-style:

1. **Surveying the Battlefield**: Jiraiya begins by assessing the battlefield, examining the `grid` matrix. He notes that it\'s an `n x n` matrix and takes note of the range of values it contains (`-99` to `99`).

2. **Preparing for Battle**: Armed with this knowledge, Jiraiya prepares his strategy. He decides to use dynamic programming to solve the problem efficiently. He creates a 2D array called `dp` of size `n x n` to store the minimum falling path sums. Each element of `dp` will represent the minimum sum of a falling path ending at that position.

3. **Initializing the Battlefield**: Before diving into battle, Jiraiya sets each element of `dp` to `-1` to mark them as uninitialized. This way, he can easily identify which elements have been visited during his traversal.

4. **Starting the Descent**: Jiraiya begins his descent into the battlefield, starting from the first row of the `grid` matrix. For each cell in the first row, he sets the corresponding cell in `dp` to the value of that cell in the `grid`. After all, in the first row, there\'s only one choice of path \u2013 the cell itself.

5. **Traversing the Terrain**: Now, Jiraiya moves on to subsequent rows, carefully calculating the falling path sums for each cell. For each cell in the current row, he considers all possible paths from the previous row, making sure not to step on the same column twice in a row.

6. **Choosing the Path Wisely**: Jiraiya compares the falling path sums from different paths and selects the one with the minimum sum. He updates the corresponding cell in `dp` with this minimum sum.

7. **Emerging Victorious**: After reaching the last row of the battlefield, Jiraiya scans through the `dp` array to find the minimum sum among all the paths. This minimum sum represents the answer he\'s been seeking \u2013 the minimum sum of a falling path with non-zero shifts.

8. **Celebrating Victory**: With the mission accomplished, Jiraiya emerges victorious from the battlefield, having successfully navigated the treacherous terrain and outsmarted his opponents with his cunning strategy and ninja skills. Victory is sweet, indeed!

**Dry-Run**

Of course, let\'s dry run the given example step by step:

1. **Initialization**: Initialize `dp` matrix to store minimum path sums.
   - `dp` matrix:

   - The first row of `dp` is filled with the values from the first row of the `grid`.

2. **Iteration**:
   - For each subsequent row, iterate through each column and update the `dp` matrix with the minimum sum.
   - For the second row:
     - For each cell, consider all possible paths from the previous row except for the column of the current cell.
     - Update the current cell with the minimum sum obtained from the previous row and add the value from the current grid cell.
   - The `dp` matrix after the second row iteration:

   - The third row will have similar calculations, resulting in:

     [ 1,  2,  3]
     [ 6,  6,  7]
     [13, 14, 15]
    C++ []
class Solution {
public:
    int minFallingPathSum(vector<vector<int>>& grid) {
        int n = grid.size(), res = INT_MAX;
        vector<vector<int>> dp(n, vector<int>(n, -1));

        for(int j = 0; j < n; ++j) {
            dp[0][j] = grid[0][j];
        }

        for(int i = 1; i < n; ++i) {
            for(int j = 0; j < n; ++j) {
                int temp = INT_MAX;

                for(int k = 0; k < n; ++k) {
                    if(k != j) {
                        temp = min(temp, grid[i][j] + dp[i - 1][k]);
                    }

                    dp[i][j] = temp;
                }
            }
        }

        for(int j = 0; j < n; ++j) {
            res = min(res, dp[n - 1][j]);
        }

        return res;
    }
};
java []
class Solution {
    public int minFallingPathSum(int[][] grid) {
        int n = grid.length, res = Integer.MAX_VALUE;
        int[][] dp = new int[n][n];
        for(int row[] : dp) {
            Arrays.fill(row, -1);
        }

        for(int j = 0; j < n; ++j) {
            dp[0][j] = grid[0][j];
        }

        for(int i = 1; i < n; ++i) {
            for(int j = 0; j < n; ++j) {
                int temp = Integer.MAX_VALUE;

                for(int k = 0; k < n; ++k) {
                    if(j != k) {
                        temp = Math.min(temp, grid[i][j] + dp[i - 1][k]);
                    }

                    dp[i][j] = temp;
                }
            }
        }

        for(int j = 0; j < n; ++j) {
            res = Math.min(res, dp[n - 1][j]);
        }

        return res;
    }
}
python []
class Solution:
    def minFallingPathSum(self, grid: List[List[int]]) -> int:
        n, res = len(grid), float(\'inf\')
        dp = [[-1] * n for _ in range(n)]

        for j in range(n):
            dp[0][j] = grid[0][j]

        for i in range(1, n):
            for j in range(n):
                temp = float(\'inf\')

                for k in range(n):
                    if j != k:
                        temp = min(temp, grid[i][j] + dp[i - 1][k])

                dp[i][j] = temp

        for j in range(n):
            res = min(res, dp[n - 1][j])

        return res
javascript []
/**
 * @param {number[][]} grid
 * @return {number}
 */
var minFallingPathSum = function(grid) {
    const n = grid.length;
    let res = Infinity;
    const dp = new Array(n).fill().map(() => new Array(n).fill(-1));

    for(let j = 0; j < n; ++j) {
        dp[0][j] = grid[0][j];
    }

    for(let i = 1; i < n; ++i) {
        for(let j = 0; j < n; ++j) {
            let temp = Infinity;

            for(let k = 0; k < n; ++k) {
                if(j !== k) {
                    temp = Math.min(temp, grid[i][j] + dp[i - 1][k]);
                }
            }

            dp[i][j] = temp;
        }
    }

    for(let j = 0; j < n; ++j) {
        res = Math.min(res, dp[n - 1][j]);
    }

    return res;
};

```

_Explanation source: [original post](https://leetcode.com/problems/minimum-falling-path-sum-ii/solutions/5073439/)_

```java
import java.util.*;

public class Solution1289_MinimumFallingPathSumIi_Approach1 {
    public int minFallingPathSum(int[][] grid) {
        // We can select any element from the first row. We will select
        // the element which leads to minimum sum.
        int answer = Integer.MAX_VALUE;
        for (int col = 0; col < grid.length; col++) {
            answer = Math.min(answer, optimal(0, col, grid));
        }

        // Return the minimum sum
        return answer;
    }

    // The optimal(row, col) function returns the minimum sum of a
    // falling path with non-zero shifts, starting from grid[row][col]
    int optimal(int row, int col, int[][] grid) {
        // If the last row, then return the value of the cell itself
        if (row == grid.length - 1) {
            return grid[row][col];
        }

        // Select grid[row][col], and move on to next row. For next
        // row, choose the cell that leads to the minimum sum
        int nextMinimum = Integer.MAX_VALUE;
        for (int nextRowCol = 0; nextRowCol < grid.length; nextRowCol++) {
            if (nextRowCol != col) {
                nextMinimum = Math.min(nextMinimum, optimal(row + 1, nextRowCol, grid));
            }
        }

        // Minimum cost from this cell
        return grid[row][col] + nextMinimum;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1289_MinimumFallingPathSumIi_Approach2.java`](./Solution1289_MinimumFallingPathSumIi_Approach2.java)

```java
import java.util.*;

public class Solution1289_MinimumFallingPathSumIi_Approach2 {
    // Initialize a hash map to cache the result of each sub-problem
    Map<Pair<Integer, Integer>, Integer> memo = new HashMap<>();

    public int minFallingPathSum(int[][] grid) {
        // We can select any element from the first row. We will select
        // the element which leads to minimum sum.
        int answer = Integer.MAX_VALUE;
        for (int col = 0; col < grid.length; col++) {
            answer = Math.min(answer, optimal(0, col, grid));
        }

        // Return the minimum sum
        return answer;
    }

    // The optimal(row, col) function returns the minimum sum of a
    // falling path with non-zero shifts, starting from grid[row][col]
    int optimal(int row, int col, int[][] grid) {
        // If the last row, then return the value of the cell itself
        if (row == grid.length - 1) {
            return grid[row][col];
        }

        // If the result of this sub-problem is already cached
        if (memo.containsKey(new Pair<>(row, col))) {
            return memo.get(new Pair<>(row, col));
        }

        // Select grid[row][col], and move on to next row. For next
        // row, choose the cell that leads to the minimum sum
        int nextMinimum = Integer.MAX_VALUE;
        for (int nextRowCol = 0; nextRowCol < grid.length; nextRowCol++) {
            if (nextRowCol != col) {
                nextMinimum = Math.min(nextMinimum, optimal(row + 1, nextRowCol, grid));
            }
        }

        // Minimum cost from this cell
        memo.put(new Pair<>(row, col), grid[row][col] + nextMinimum);
        return memo.get(new Pair<>(row, col));
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1289_MinimumFallingPathSumIi_Approach3.java`](./Solution1289_MinimumFallingPathSumIi_Approach3.java)

```java
import java.util.*;

public class Solution1289_MinimumFallingPathSumIi_Approach3 {
    public int minFallingPathSum(int[][] grid) {
        // Initialize a two-dimensional array to cache the result of each sub-problem
        int[][] memo = new int[grid.length][grid.length];

        // Fill the base case
        for (int col = 0; col < grid.length; col++) {
            memo[grid.length - 1][col] = grid[grid.length - 1][col];
        }

        // Fill the recursive cases
        for (int row = grid.length - 2; row >= 0; row--) {
            for (int col = 0; col < grid.length; col++) {
                // Select minimum from valid cells of next row
                int nextMinimum = Integer.MAX_VALUE;
                for (int nextRowCol = 0; nextRowCol < grid.length; nextRowCol++) {
                    if (nextRowCol != col) {
                        nextMinimum = Math.min(nextMinimum, memo[row + 1][nextRowCol]);
                    }
                }

                // Minimum cost from this cell
                memo[row][col] = grid[row][col] + nextMinimum;
            }
        }

        // Find the minimum from the first row
        int answer = Integer.MAX_VALUE;
        for (int col = 0; col < grid.length; col++) {
            answer = Math.min(answer, memo[0][col]);
        }

        // Return the answer
        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1289_MinimumFallingPathSumIi_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1289_minimum_falling_path_sum_ii/java/Solution1289_MinimumFallingPathSumIi_Approach1Test.java)
- [`Solution1289_MinimumFallingPathSumIi_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1289_minimum_falling_path_sum_ii/java/Solution1289_MinimumFallingPathSumIi_Approach2Test.java)
- [`Solution1289_MinimumFallingPathSumIi_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1289_minimum_falling_path_sum_ii/java/Solution1289_MinimumFallingPathSumIi_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
