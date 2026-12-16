<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #931 — Minimum Falling Path Sum

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#931** | 🟡 Medium | Array, Dynamic Programming, Matrix | [`Solution0931_MinimumFallingPathSum_Approach1.java`](./Solution0931_MinimumFallingPathSum_Approach1.java) · [`Solution0931_MinimumFallingPathSum_Approach2.java`](./Solution0931_MinimumFallingPathSum_Approach2.java) | [Open Problem](https://leetcode.com/problems/minimum-falling-path-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an `n x n` array of integers `matrix`, return _the**minimum sum** of any **falling path** through_ `matrix`.

A **falling path** starts at any element in the first row and chooses the element in the next row that is either directly below or diagonally left/right. Specifically, the next element from position `(row, col)` will be `(row + 1, col - 1)`, `(row + 1, col)`, or `(row + 1, col + 1)`.

**Example 1:**

![](./images/lc_0931_minimum_falling_path_sum_img1.jpg)
    
    
    **Input:** matrix = [[2,1,3],[6,5,4],[7,8,9]]
    **Output:** 13
    **Explanation:** There are two falling paths with a minimum sum as shown.
    

**Example 2:**

![](./images/lc_0931_minimum_falling_path_sum_img2.jpg)
    
    
    **Input:** matrix = [[-19,57],[-40,-5]]
    **Output:** -59
    **Explanation:** The falling path with a minimum sum is shown.
    

**Constraints:**

  * `n == matrix.length == matrix[i].length`
  * `1 <= n <= 100`
  * `-100 <= matrix[i][j] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 💡DP | ✅4 Approaches | Space Opt, Tabulation, Memo, Recursion | 💕Java Solution — [`Solution0931_MinimumFallingPathSum_Approach1.java`](./Solution0931_MinimumFallingPathSum_Approach1.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
      just Figure out the recursion pattern write the
      code while taking care of :

      1. "Base Case" and "Out of Bound Condition".
      2. Try Out to Cover All the Possible Path.
      3. Do the final calculation.

      And Then Apply MEMO -> Tabulation -> Space Optimization
      just by figuring out pattern.

_Explanation source: [original post](https://leetcode.com/problems/minimum-falling-path-sum/solutions/6774086/)_

```java
import java.util.*;

public class Solution0931_MinimumFallingPathSum_Approach1 {
    public int minFallingPathSum(int[][] matrix) {
        // ham start karenge last row ke kisi bhi ek element se...starting row ke kisi bhi ek element tak.
        int n = matrix[0].length;
        int m = matrix.length;
        int min = Integer.MAX_VALUE;

        // Recursion..
        // for(int j = 0; j < n; j++){
        //     min = Math.min(recursion(matrix, m-1, j), min);
        // }
        //  return min;

        // Memoization.. (Top Down)
        // int dp[][] = new int[m][n];
        // for(int arr[] : dp){
        //     Arrays.fill(arr, -1);
        // }
        // for(int j = 0; j < n; j++){
        //     min = Math.min(memo(matrix, m-1, j, dp), min);
        // }
        //  return min;



        // Tabulation (Bottom Up)
        // return tabulation(matrix, m, n);


        // Space Optimization..
        return spaceOpt(matrix, m, n);
    }

    public int recursion(int grid[][], int i, int j) {
        // base case aur out of bound wala case likh lo
        if (j < 0 || j >= grid[0].length) {
            return Integer.MAX_VALUE / 100;
        }
        if (i == 0) {
            return grid[i][j];
        }

        // traverse all the paths.. 
        int up = grid[i][j] + recursion(grid, i - 1, j);
        int leftDigonal = grid[i][j] + recursion(grid, i - 1, j - 1);
        int rightDigonal = grid[i][j] + recursion(grid, i - 1, j + 1);

        // do the final calculation..
        return Math.min(up, Math.min(leftDigonal, rightDigonal));
    }

    // Memo (Top Down)
    public int memo(int grid[][], int i, int j, int dp[][]) {
        if (j < 0 || j >= grid[0].length) {
            return Integer.MAX_VALUE / 100;
        }
        if (i == 0) {
            return grid[i][j];
        }

        if (dp[i][j] != -1)
            return dp[i][j];

        int up = grid[i][j] + memo(grid, i - 1, j, dp);
        int leftDigonal = grid[i][j] + memo(grid, i - 1, j - 1, dp);
        int rightDigonal = grid[i][j] + memo(grid, i - 1, j + 1, dp);

        return dp[i][j] = Math.min(up, Math.min(leftDigonal, rightDigonal));
    }

    // Tabulation (Buttom Up)
    public int tabulation(int grid[][], int m, int n) {
        int dp[][] = new int[m][n];

        // base case toh ho gya..
        for (int j = 0; j < n; j++) {
            dp[0][j] = grid[0][j];
        }

        // traverse all paths..
        for (int i = 1; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int up = grid[i][j] + dp[i - 1][j];

                int leftDigonal = grid[i][j];
                if (j > 0) {
                    leftDigonal += dp[i - 1][j - 1];
                }else{
                    leftDigonal += Integer.MAX_VALUE/100;
                }
                int rightDigonal = grid[i][j];
                if (j < n - 1) {
                    rightDigonal += dp[i - 1][j + 1];
                }else{
                    rightDigonal += Integer.MAX_VALUE/100;
                }

                // taking mininum (final calculation)
                dp[i][j] = Math.min(up, Math.min(leftDigonal, rightDigonal));
            }
        }

        int min = Integer.MAX_VALUE;
        for (int j = 0; j < n; j++) {
            min = Math.min(min, dp[m - 1][j]);
        }
        return min;
    }
    // Space Optimization.
    public int spaceOpt(int grid[][], int m, int n) {
        int prev[] = new int[n];

        // base case toh ho gya..
        for (int j = 0; j < n; j++) {
            prev[j] = grid[0][j];
        }

        // traverse all paths..
        for (int i = 1; i < m; i++) {
            int curr[] = new int[n];
            for (int j = 0; j < n; j++) {
                int up = grid[i][j] + prev[j];

                int leftDigonal = grid[i][j];
                if (j > 0) {
                    leftDigonal += prev[j - 1];
                }else{
                    leftDigonal += Integer.MAX_VALUE/100;
                }
                int rightDigonal = grid[i][j];
                if (j < n - 1) {
                    rightDigonal += prev[j + 1];
                }else{
                    rightDigonal += Integer.MAX_VALUE/100;
                }

                // taking mininum (final calculation)
                curr[j] = Math.min(up, Math.min(leftDigonal, rightDigonal));
            }
            prev = curr;
        }

        int min = Integer.MAX_VALUE;
        for (int j = 0; j < n; j++) {
            min = Math.min(min, prev[j]);
        }
        return min;
    }
}
```

### 💡 Approach 2: NeetCode Optimal Java — [`Solution0931_MinimumFallingPathSum_Approach2.java`](./Solution0931_MinimumFallingPathSum_Approach2.java)

```java
import java.util.*;

/*----------------------------------
  Time Complexity: O(n^2)
  Space Complexity: (1)
----------------------------------*/ 

public class Solution0931_MinimumFallingPathSum_Approach2 {
    public int minFallingPathSum(int[][] matrix) {
        int N = matrix.length;

        for(int r = 1; r < N; r++){
            for(int c = 0; c < N; c++){
                int mid = matrix[r-1][c];
                int left = (c > 0)? matrix[r-1][c-1]: Integer.MAX_VALUE;
                int right = (c < N-1)? matrix[r-1][c+1]: Integer.MAX_VALUE;
                matrix[r][c] = matrix[r][c] + Math.min(left, Math.min(mid, right));
            }
        }
        int res = Integer.MAX_VALUE;
        for(int i = 0; i < N; i++){
            res = Math.min(res, matrix[N-1][i]);
        }
        return res;
    }
}

/*----------------------------------
  Time Complexity: O(n^2)
  Space Complexity: (n^2)
----------------------------------*/  

class Solution {
    public int minFallingPathSum(int[][] matrix) {
        int n = matrix.length;
        int[][] dp = new int[n+1][n+1];

        for(int i = n-1; i >= 0; i--){
            for(int j = 0; j < n; j++){
                if(j == 0)
                    dp[i][j] = matrix[i][j] + Math.min(dp[i+1][j], dp[i+1][j+1]);
                else if (j == n-1) {
                    dp[i][j] = matrix[i][j] + Math.min(dp[i+1][j-1], dp[i+1][j]);
                } else{
                    int min = dp[i+1][j-1];
                    if(dp[i+1][j] < min)
                        min = dp[i+1][j];
                    if(dp[i+1][j+1] < min)
                        min = dp[i+1][j+1];

                    dp[i][j] = matrix[i][j] + min;
                }
            }
        }
        int res = Integer.MAX_VALUE;
        for(int i=0; i<n; i++)
            res = Math.min(res, dp[0][i]);

        return res;    
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0931_MinimumFallingPathSum_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0931_minimum_falling_path_sum/java/Solution0931_MinimumFallingPathSum_Approach1Test.java)
- [`Solution0931_MinimumFallingPathSum_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0931_minimum_falling_path_sum/java/Solution0931_MinimumFallingPathSum_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
