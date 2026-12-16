<a id="top"></a>

[← Back to Graphs & Shortest Path](../../README.md)

<div align="center">

# 🧩 #2328 — Number of Increasing Paths in a Grid

### *Graphs & Shortest Path · Array, Dynamic Programming, Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Memoization, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2328** | 🔴 Hard | Array, Dynamic Programming, Depth-First Search, Breadth-First Search, Graph Theory, Topological Sort, Memoization, Matrix | [`Solution2328_NumberOfIncreasingPathsInAGrid.java`](./Solution2328_NumberOfIncreasingPathsInAGrid.java) | [Open Problem](https://leetcode.com/problems/number-of-increasing-paths-in-a-grid/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `m x n` integer matrix `grid`, where you can move from a cell to any adjacent cell in all `4` directions.

Return _the number of**strictly** **increasing** paths in the grid such that you can start from **any** cell and end at **any** cell. _Since the answer may be very large, return it **modulo** `10^9 + 7`.

Two paths are considered different if they do not have exactly the same sequence of visited cells.

**Example 1:**

![](./images/lc_2328_number_of_increasing_paths_in_a_grid_img1.png)
    
    
    **Input:** grid = [[1,1],[3,4]]
    **Output:** 8
    **Explanation:** The strictly increasing paths are:
    - Paths with length 1: [1], [1], [3], [4].
    - Paths with length 2: [1 -> 3], [1 -> 4], [3 -> 4].
    - Paths with length 3: [1 -> 3 -> 4].
    The total number of paths is 4 + 3 + 1 = 8.
    

**Example 2:**
    
    
    **Input:** grid = [[1],[2]]
    **Output:** 3
    **Explanation:** The strictly increasing paths are:
    - Paths with length 1: [1], [2].
    - Paths with length 2: [1 -> 2].
    The total number of paths is 2 + 1 = 3.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 1000`
  * `1 <= m * n <= 10^5`
  * `1 <= grid[i][j] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: NeetCode Optimal Java — [`Solution2328_NumberOfIncreasingPathsInAGrid.java`](./Solution2328_NumberOfIncreasingPathsInAGrid.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**) Guys Please VoteUp**

The code provided seems to be solving a problem related to counting paths in a grid. However, without a clear problem statement, it\'s difficult to provide specific intuition.

**Approach**

The code uses a dynamic programming approach to count the number of paths in the given grid. It employs memoization to avoid redundant calculations. The countPaths method initializes a 2D array dp to store the number of paths for each grid cell. It then iterates through each cell in the grid and calls the solve method to calculate the number of paths starting from that cell.

The solve method takes the current grid, cell coordinates, the previous value (for comparison), and the memoization array dp. It first checks the base cases: if the current cell is out of bounds or has a value less than or equal to the previous value, it returns 0. If the result for the current cell is already calculated and stored in dp, it directly returns the stored value.

If the base cases are not met, the method recursively calls itself for the left, right, up, and down neighboring cells. It passes the current cell value as the new previous value to ensure that paths only move to cells with greater values. The results from these recursive calls are summed up, and 1 is added to account for the current cell. The sum is then stored in dp for memoization.

Finally, the countPaths method returns the total number of paths calculated for all cells in the grid

**Complexity**

Time complexity: The time complexity of the countPaths method is O(n * m), where n and m are the dimensions of the grid. This is because it iterates through each cell in the grid exactly once. The solve method has recursive calls, but each cell\'s result is memoized, ensuring that each cell is calculated only once.

Space complexity: The space complexity of the code is O(n * m) as well. It is determined by the memoization array dp, which has the same dimensions as the grid. The memory usage is proportional to the number of cells in the grid.

Overall, the code uses a dynamic programming approach with memoization to efficiently calculate the number of paths in a grid.

**Java Code**

**C++ Code**

**Python3 Code**

**Java Code Explaination**

The code represents a Solution class with two methods: countPaths and solve. Here\'s an explanation of each part:

The class-level variable mod is set to (int)(1e9+7), which is a common approach to store a large constant value for modulo operations.

The countPaths method takes a 2D grid as input and returns the total number of paths. It initializes variables n and m with the dimensions of the grid. It also creates a 2D array dp with the same dimensions to store the number of paths for each cell.

The dp array is initialized with -1 using the Arrays.fill method. This is done to indicate that the paths for each cell have not been calculated yet.

The paths variable is initialized to 0 to store the cumulative number of paths.

The nested for loops iterate through each cell in the grid using the variables i and j.

Within the loops, the solve method is called for each cell to calculate the number of paths starting from that cell. The solve method is passed the grid, the current cell coordinates (i and j), the previous value (initialized as -1), and the dp array.

The solve method first checks if the current cell is out of bounds or if its value is less than or equal to the previous value. If so, it returns 0 indicating that no paths are possible from that cell.

If the base cases are not met, the method checks if the result for the current cell has already been calculated and stored in the dp array. If so, it directly returns the stored value.

If the base cases are not met and the result is not stored in dp, the method proceeds to recursively call itself for the neighboring cells (left, right, up, and down). It passes the current cell\'s value as the new previous value to ensure that paths only move to cells with greater values.

The results from the recursive calls (left, right, up, and down) are summed up, and 1 is added to account for the current cell. The modulo operation % mod is applied to keep the result within the given modulo value.

Finally, the calculated result is stored in the dp array for memoization, and it is also returned as the result of the solve method.

The cumulative paths variable in the countPaths method is updated by adding the result of the solve method for each cell. The modulo operation % mod is applied to keep the result within the given modulo value.

After iterating through all the cells, the paths variable contains the total number of paths in the grid, and it is returned as the final result of the countPaths method.

In summary, the code uses a dynamic programming approach with memoization to efficiently calculate the number of paths in a grid. The solve method handles the recursive calculation for each cell, storing intermediate results in the dp array to avoid redundant calculations. The countPaths method orchestrates the process by iterating through each cell and accumulating the results.

_Explanation source: [original post](https://leetcode.com/problems/number-of-increasing-paths-in-a-grid/solutions/3650111/)_

```java
import java.util.*;

//Exactly similar to : 329. Longest Increasing Path in a Matrix

public class Solution2328_NumberOfIncreasingPathsInAGrid {

    long mod = (long) Math.pow(10, 9) + 7;

    public int countPaths(int[][] grid) {
        int m = grid.length, n = grid[0].length;
        long[][] dp = new long[m][n];
        for (int i = 0; i < grid.length; i++) {
            for (int j = 0; j < grid[0].length; j++) {
                if (dp[i][j] == 0) {
                    dfs(grid, dp, i, j, m, n, -1);
                }
            }
        }
        long sum = 0;
        for (long[] d : dp) {
            for (long i : d) {
                sum = (sum + i) % mod;
            }
        }
        return (int) sum;
    }

    public long dfs(
        int[][] grid,
        long[][] dp,
        int i,
        int j,
        int m,
        int n,
        int prevValue
    ) {
        if (
            i < 0 || j < 0 || i >= m || j >= n || prevValue >= grid[i][j]
        ) return 0;
        if (dp[i][j] != 0) return dp[i][j];
        prevValue = grid[i][j];
        long left = dfs(grid, dp, i, j - 1, m, n, prevValue) % mod;
        long bottom = dfs(grid, dp, i + 1, j, m, n, prevValue) % mod;
        long right = dfs(grid, dp, i, j + 1, m, n, prevValue) % mod;
        long top = dfs(grid, dp, i - 1, j, m, n, prevValue) % mod;
        dp[i][j] = (1 + left + top + bottom + right) % mod;
        return dp[i][j];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2328_NumberOfIncreasingPathsInAGridTest.java`](../../../../../../test/java/leetcode/graphs/lc_2328_number_of_increasing_paths_in_a_grid/java/Solution2328_NumberOfIncreasingPathsInAGridTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
