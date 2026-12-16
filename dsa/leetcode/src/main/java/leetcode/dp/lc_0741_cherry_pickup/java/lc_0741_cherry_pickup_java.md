<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #741 — Cherry Pickup

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#741** | 🔴 Hard | Array, Dynamic Programming, Matrix | [`Solution0741_CherryPickup_Approach1.java`](./Solution0741_CherryPickup_Approach1.java) · [`Solution0741_CherryPickup_Approach2.java`](./Solution0741_CherryPickup_Approach2.java) · [`Solution0741_CherryPickup_Approach3.java`](./Solution0741_CherryPickup_Approach3.java) | [Open Problem](https://leetcode.com/problems/cherry-pickup/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an `n x n` `grid` representing a field of cherries, each cell is one of three possible integers.

  * `0` means the cell is empty, so you can pass through,
  * `1` means the cell contains a cherry that you can pick up and pass through, or
  * `-1` means the cell contains a thorn that blocks your way.



Return _the maximum number of cherries you can collect by following the rules below_ :

  * Starting at the position `(0, 0)` and reaching `(n - 1, n - 1)` by moving right or down through valid path cells (cells with value `0` or `1`).
  * After reaching `(n - 1, n - 1)`, returning to `(0, 0)` by moving left or up through valid path cells.
  * When passing through a path cell containing a cherry, you pick it up, and the cell becomes an empty cell `0`.
  * If there is no valid path between `(0, 0)` and `(n - 1, n - 1)`, then no cherries can be collected.



**Example 1:**

![](./images/lc_0741_cherry_pickup_img1.jpg)
    
    
    **Input:** grid = [[0,1,-1],[1,0,-1],[1,1,1]]
    **Output:** 5
    **Explanation:** The player started at (0, 0) and went down, down, right right to reach (2, 2).
    4 cherries were picked up during this single trip, and the matrix becomes [[0,1,-1],[0,0,-1],[0,0,0]].
    Then, the player went left, up, up, left to return home, picking up one more cherry.
    The total number of cherries picked up is 5, and this is the maximum possible.
    

**Example 2:**
    
    
    **Input:** grid = [[1,1,-1],[1,-1,1],[-1,1,1]]
    **Output:** 0
    

**Constraints:**

  * `n == grid.length`
  * `n == grid[i].length`
  * `1 <= n <= 50`
  * `grid[i][j]` is `-1`, `0`, or `1`.
  * `grid[0][0] != -1`
  * `grid[n - 1][n - 1] != -1`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0741_CherryPickup_Approach1.java`](./Solution0741_CherryPickup_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
This glorious question seems to be another easy one of dfs traversal using recursion and dynamic programming until we hit the part where we have to return from (n-1,n-1) to (0,0) while picking up maximum cherries again.

This naive intuition of computing the maximum cherries collected separately for both paths: one from (0, 0) to (n-1, n-1) and another from (n-1, n-1) back to (0, 0) is wrong in several testcases and here\'s a glimpse of how the intution will look like :
**- **Naive Intuition : 1** ( Incorrect )**

To traverse till the (n-1,n-1) while picking up maximum cherries using simple recursion and dp , then another recursion call which traverses from (n-1,n-1)  till (0,0) maximising the no. of cherries.

- **Approach of this intution will be :**
Certainly! Here are the key points of the algorithm:

Sure, here are the key points concisely:

1. **Initialization**:
   - If the grid has only one cell, return its value.
   - Create a copy of the grid (`grid2`).
   - Initialize a 2D array (`dp`) with -1.

2. **First Path (Top-Left to Bottom-Right)**:  **Helper1 function**
   - Calculate the maximum cherries collected from top-left to bottom-right using a helper function.
   - Update the copied grid (`grid2`) to remove cherries collected.

3. **Check for Early Termination**:
   - If the bottom-right cell has a cherry in both grids, return 0.

4. **Second Path (Bottom-Right to Top-Left)**:    **Helper2 function**
   - Reset `dp`.
   - Calculate the maximum cherries collected from bottom-right to top-left using another helper function.

5. **Combine Results**:
   - Sum the cherries collected from both paths and return the total.

**Failure of this approach**
-  Incorrect Path Marking
In this helper function, it attempts to mark the path by setting certain cells in grid2 to 0 when they are part of the path being explored. However, this marking isn\'t correctly managed across different paths or backtracks, which can lead to incorrect assumptions in the second part of this algorithm (helper2).

---

**- **Intuition : 2 ( Correct )**

The question clearly states that the path which we traverse will be rejected and another path will be traversed to maximise the no. of cherries during homecoming to (0,0) . Now when we dry run this statement in the following pictogtaphic dry run

- When Person moves from (0,0) -> (2,2) with moves
       - Down -> Down -> Right -> Right

- When Person moves from (2,2) -> (0,0) with moves
       - Left -> Up -> Up -> Left

- These 2 dry runs when combined into one will look like this

**Kaboom** \uD83C\uDF89\uD83C\uDF89**

This is exactly what we were looking for after first failed intuition , that is :
**the combined dry run**  -> looks like two different people walking from the same starting point towards (n-1,n-1) while covering up cherries in their maximised way.**

- Notice that when they encounter the same cell that is (2,1) the cherry is only added once that is because the first person would have taken that cherry earlier during traversal.

**Approach**

<!-- Describe your approach to solving the problem. -->
We will need a :
**DP array of size n^3** (n : grid.length) to store the r1, c1 , c2 for memoisation**

We won\'t store r2 as it will be specified for each recursive call as it follows r1+c1=r2+c2 as if the other person will always either right or down when first person moves .

Step By Step Approach will be :
1. The helper function will be called with arguments as (grid,dp,r1,c1,c2)
2. The following if conditions will be checked
         a. The out of bounds for r1,c1,r2,c2 and grid[r1][c1] or grid[r2][c2] is -1 , if true return Integer.MIN_VAlUE
         b. The r1 and c1 if reach (n-1,n-1) then return the value stored there.
         c. The dp check : if the value is already stored return the value in r1,c1,c2 lest compute the value .
3. The cherry of current cell will be added after checking if the two persons are on same cell if they are add cherry only once lest add the cherry seperately for both the persons.
4. then recursive calls for 4 seperate cases is made for finding maximum cherries in subsequent cases :
**Combination of moves of P1 and P2**

| P1 | P2 | r1 | c1 | r2 | c2 |
|----|----|----|----|----|----|
| Down   |  Down  |  r1+1  | c1 + 0   |  r1+1+c1-c2=+1   |  c2+0  |
| Down   |  Right  |  r1+1  | c1 + 0  | r1+c1-c2=+0 |  c2+1  |
| Right  |  Down  |  r1  | c1 + 1  | r1+c1+1-c2=+1   |  c2+0  |
| Right   |  Right  |  r1  | c1 + 1   | r1+c1-c2=+0   |  c2+1  |

5. The maxcherries are checked if that value is Integer.MIN_VALUE if that is then return maxcherries lest return maxcherries+cherry .

**Complexity**

- Time complexity: O(n^3) - due to the number of unique states and recursive calls.

<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:  O(n^3) - due to the memoization array.
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**\u2764\uFE0F\uD83E\uDEC2**

_Explanation source: [original post](https://leetcode.com/problems/cherry-pickup/solutions/5478591/)_

```java
import java.util.*;

public class Solution0741_CherryPickup_Approach1 {
    public int cherryPickup(int[][] grid) {
        int ans = 0;
        int[][] path = bestPath(grid);
        if (path == null) {
            return 0;
        }
        for (int[] step: path) {
            ans += grid[step[0]][step[1]];
            grid[step[0]][step[1]] = 0;
        }

        for (int[] step: bestPath(grid)) {
            ans += grid[step[0]][step[1]];
        }

        return ans;
    }

    public int[][] bestPath(int[][] grid) {
        int N = grid.length;
        int[][] dp = new int[N][N];
        for (int[] row: dp) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }
        dp[N - 1][N - 1] = grid[N - 1][N - 1];
        for (int i = N - 1; i >= 0; --i) {
            for (int j = N - 1; j >= 0; --j) {
                if (grid[i][j] >= 0 && (i != N - 1 || j != N - 1)) {
                    dp[i][j] = Math.max(i + 1 < N ? dp[i + 1][j] : Integer.MIN_VALUE,
                                        j + 1 < N ? dp[i][j + 1] : Integer.MIN_VALUE);
                    dp[i][j] += grid[i][j];
                }
            }
        }
        if (dp[0][0] < 0) {
            return null;
        }
        int[][] ans = new int[2 * N - 1][2];
        int i = 0, j = 0, t = 0;
        while (i != N - 1 || j != N - 1) {
            if (j + 1 == N || i + 1 < N && dp[i + 1][j] >= dp[i][j + 1]) {
                i++;
            }
            else {
                j++;
            }

            ans[t][0] = i;
            ans[t][1] = j;
            t++;
        }
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0741_CherryPickup_Approach2.java`](./Solution0741_CherryPickup_Approach2.java)

```java
import java.util.*;

public class Solution0741_CherryPickup_Approach2 {
    int[][][] memo;
    int[][] grid;
    int N;
    public int cherryPickup(int[][] grid) {
        this.grid = grid;
        N = grid.length;
        memo = new int[N][N][N];
        for (int[][] layer: memo) {
            for (int[] row: layer) {
                Arrays.fill(row, Integer.MIN_VALUE);
            }
        }
        return Math.max(0, dp(0, 0, 0));
    }
    public int dp(int r1, int c1, int c2) {
        int r2 = r1 + c1 - c2;
        if (N == r1 || N == r2 || N == c1 || N == c2 ||
                grid[r1][c1] == -1 || grid[r2][c2] == -1) {
            return -999999;        
        } else if (r1 == N - 1 && c1 == N - 1) {
            return grid[r1][c1];
        } else if (memo[r1][c1][c2] != Integer.MIN_VALUE) {
            return memo[r1][c1][c2];
        } else {
            int ans = grid[r1][c1];
            if (c1 != c2) {
                ans += grid[r2][c2];
            }
            ans += Math.max(Math.max(dp(r1, c1 + 1, c2 + 1), dp(r1 + 1, c1, c2 + 1)),
                            Math.max(dp(r1, c1 + 1, c2), dp(r1 + 1, c1, c2)));
            memo[r1][c1][c2] = ans;
            return ans;
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0741_CherryPickup_Approach3.java`](./Solution0741_CherryPickup_Approach3.java)

```java
import java.util.*;

public class Solution0741_CherryPickup_Approach3 {
    public int cherryPickup(int[][] grid) {
        int N = grid.length;
        int[][] dp = new int[N][N];
        for (int[] row: dp) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }
        dp[0][0] = grid[0][0];

        for (int t = 1; t <= 2*N - 2; ++t) {
            int[][] dp2 = new int[N][N];
            for (int[] row: dp2) {
                Arrays.fill(row, Integer.MIN_VALUE);
            }

            for (int i = Math.max(0, t - (N - 1)); i <= Math.min(N - 1, t); ++i) {
                for (int j = Math.max(0, t - (N - 1)); j <= Math.min(N - 1, t); ++j) {
                    if (grid[i][t - i] == -1 || grid[j][t - j] == -1) {
                        continue;
                    }                    
                    int val = grid[i][t-i];
                    if (i != j) {
                        val += grid[j][t - j];
                    }
                    for (int pi = i - 1; pi <= i; ++pi) {
                        for (int pj = j - 1; pj <= j; ++pj) {
                            if (pi >= 0 && pj >= 0) {
                                dp2[i][j] = Math.max(dp2[i][j], dp[pi][pj] + val);
                            }
                        }
                    }
                }
            }
            dp = dp2;
        }
        return Math.max(0, dp[N - 1][N - 1]);
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0741_CherryPickup_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0741_cherry_pickup/java/Solution0741_CherryPickup_Approach1Test.java)
- [`Solution0741_CherryPickup_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0741_cherry_pickup/java/Solution0741_CherryPickup_Approach2Test.java)
- [`Solution0741_CherryPickup_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0741_cherry_pickup/java/Solution0741_CherryPickup_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
