<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #63 — Unique Paths II

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#63** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution0063_UniquePathsIi.java`](./Solution0063_UniquePathsIi.java) | [Open Problem](https://leetcode.com/problems/unique-paths-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer array `grid`. There is a robot initially located at the **top-left corner** (i.e., `grid[0][0]`). The robot tries to move to the **bottom-right corner** (i.e., `grid[m - 1][n - 1]`). The robot can only move either down or right at any point in time.

An obstacle and space are marked as `1` or `0` respectively in `grid`. A path that the robot takes cannot include **any** square that is an obstacle.

Return _the number of possible unique paths that the robot can take to reach the bottom-right corner_.

The testcases are generated so that the answer will be less than or equal to `2 * 10^9`.

**Example 1:**

![](./images/lc_0063_unique_paths_ii_img1.jpg)
    
    
    **Input:** obstacleGrid = [[0,0,0],[0,1,0],[0,0,0]]
    **Output:** 2
    **Explanation:** There is one obstacle in the middle of the 3x3 grid above.
    There are two ways to reach the bottom-right corner:
    1. Right -> Right -> Down -> Down
    2. Down -> Down -> Right -> Right
    

**Example 2:**

![](./images/lc_0063_unique_paths_ii_img2.jpg)
    
    
    **Input:** obstacleGrid = [[0,1],[0,0]]
    **Output:** 1
    

**Constraints:**

  * `m == obstacleGrid.length`
  * `n == obstacleGrid[i].length`
  * `1 <= m, n <= 100`
  * `obstacleGrid[i][j]` is `0` or `1`.

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution0063_UniquePathsIi.java`](./Solution0063_UniquePathsIi.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Main goal is to determine the count of unique paths from the top-left corner to the bottom-right corner of a grid while accounting for obstacles in the grid. It uses dynamic programming to iteratively calculate the paths, avoiding obstacles and utilizing previously computed values to efficiently arrive at the final count.

---

**Solution Video**

Thank you for your support!

---

**Approach**

This is based on Python. Other might be different a bit.

1. Define the class `Solution` which contains the method `uniquePathsWithObstacles` that takes `obstacleGrid` as input and returns the number of unique paths.

2. Check if `obstacleGrid` is empty or if the starting cell (0, 0) is an obstacle (marked as 1). If either of these conditions is met, return 0, as there is no way to reach the destination.

3. Get the number of rows and columns in the `obstacleGrid` and store them in `rows` and `cols` variables, respectively.

4. Create an array `dp` of size `cols` to store the number of unique paths for each column. Initialize all values in `dp` to 0.

5. Set `dp[0]` to 1, representing the number of ways to reach the starting cell (0, 0).

6. Iterate through each row (`r`) in the `obstacleGrid`:

   a. For each row, iterate through each column (`c`) in the `obstacleGrid`:

      - If the current cell (`obstacleGrid[r][c]`) contains an obstacle (marked as 1), set `dp[c]` to 0, indicating that there are no paths to reach this obstacle cell.

      - Otherwise, if the current cell is not an obstacle:

        - Check if `c` is greater than 0 (i.e., not in the leftmost column). If true, update `dp[c]` by adding the value of `dp[c - 1]`. This accounts for the paths coming from the cell above (`dp[c]`) and the cell to the left (`dp[c - 1]`).

7. After iterating through all the cells in the grid, return the value of `dp[cols - 1]`, which represents the number of unique paths to reach the bottom-right cell (rows - 1, cols - 1).

In summary, this algorithm uses dynamic programming to calculate the number of unique paths from the top-left corner to the bottom-right corner of the grid while avoiding obstacles. The `dp` array is updated iteratively, taking into account the paths from the cell above and the cell to the left.

**How solution code works**

`[0, 0, 0]`
`[0, 1, 0]`
`[0, 0, 0]`

Before starting nested loop, `dp` is `[1, 0, 0]`.

1. iterating the first row and using `[1, 0, 0]`(previous result). In the end dp should be `[1, 1, 1]`
    - check `uniquePathsWithObstacles[0][0]` \u2192 `dp = [1, 0, 0]`
    - check `uniquePathsWithObstacles[0][1]` \u2192 `dp = [1, 1, 0]`
    - check `uniquePathsWithObstacles[0][2]` \u2192 `dp = [1, 1, 1]`

2. iterating the second row and using `[1, 1, 1]`(previous result). In the end dp should be `[1, 0, 1]`
    - check `uniquePathsWithObstacles[1][0]` \u2192 `dp = [1, 1, 1]`
    - check `uniquePathsWithObstacles[1][1]` \u2192 `dp = [1, 0, 1]`
    - check `uniquePathsWithObstacles[1][2]` \u2192 `dp = [1, 0, 1]`

3. iterating the thrid row and using `[1, 0, 1]`(previous result). In the end dp should be `[1, 1, 2]`
    - check `uniquePathsWithObstacles[2][0]` \u2192 `dp = [1, 0, 1]`
    - check `uniquePathsWithObstacles[2][1]` \u2192 `dp = [1, 1, 1]`
    - check `uniquePathsWithObstacles[2][2]` \u2192 `dp = [1, 1, 2]`

Output should be `2`.

**Complexity**

- Time complexity: O(rows * cols)

- Space complexity: O(cols)

**Related video**

I have an video for Unique Path I. Please check if you like.

_Explanation source: [original post](https://leetcode.com/problems/unique-paths-ii/solutions/6106874/)_

```java
import java.util.*;

//Same as unique paths 1 just one extra condition to return 0 if grid[i][j] == 1

public class Solution0063_UniquePathsIi {

    public int uniquePathsWithObstacles(int[][] grid) {
        return dfs(
            grid,
            0,
            0,
            grid.length,
            grid[0].length,
            new int[grid.length][grid[0].length]
        );
    }

    public int dfs(int[][] grid, int i, int j, int m, int n, int[][] dp) {
        if (i < 0 || j < 0 || i >= m || j >= n || grid[i][j] == 1) {
            return 0;
        }
        if (i == m - 1 && j == n - 1) {
            dp[i][j] = 1;
            return dp[i][j];
        }
        if (dp[i][j] != 0) return dp[i][j];
        int right = dfs(grid, i, j + 1, m, n, dp);
        int left = dfs(grid, i + 1, j, m, n, dp);
        dp[i][j] = right + left;
        return dp[i][j];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0063_UniquePathsIiTest.java`](../../../../../../test/java/leetcode/dp/lc_0063_unique_paths_ii/java/Solution0063_UniquePathsIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
