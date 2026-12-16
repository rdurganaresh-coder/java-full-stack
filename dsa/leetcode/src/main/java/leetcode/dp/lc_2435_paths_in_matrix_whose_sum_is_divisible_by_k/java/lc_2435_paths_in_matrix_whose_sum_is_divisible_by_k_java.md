<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2435 — Paths in Matrix Whose Sum Is Divisible by K

### *Dynamic Programming · Array, Dynamic Programming, Matrix*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2435** | 🔴 Hard | Array, Dynamic Programming, Matrix | [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1.java`](./Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1.java) · [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2.java`](./Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2.java) · [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3.java`](./Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3.java) | [Open Problem](https://leetcode.com/problems/paths-in-matrix-whose-sum-is-divisible-by-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** `m x n` integer matrix `grid` and an integer `k`. You are currently at position `(0, 0)` and you want to reach position `(m - 1, n - 1)` moving only **down** or **right**.

Return _the number of paths where the sum of the elements on the path is divisible by_`k`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](./images/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k_img1.png)
    
    
    **Input:** grid = [[5,2,4],[3,0,5],[0,7,2]], k = 3
    **Output:** 2
    **Explanation:** There are two paths where the sum of the elements on the path is divisible by k.
    The first path highlighted in red has a sum of 5 + 2 + 4 + 5 + 2 = 18 which is divisible by 3.
    The second path highlighted in blue has a sum of 5 + 3 + 0 + 5 + 2 = 15 which is divisible by 3.
    

**Example 2:**

![](./images/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k_img2.png)
    
    
    **Input:** grid = [[0,0]], k = 5
    **Output:** 1
    **Explanation:** The path highlighted in red has a sum of 0 + 0 = 0 which is divisible by 5.
    

**Example 3:**

![](./images/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k_img3.png)
    
    
    **Input:** grid = [[7,3,4,9],[2,3,6,2],[2,3,7,0]], k = 1
    **Output:** 10
    **Explanation:** Every integer is divisible by 1 so the sum of the elements on every possible path is divisible by k.
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 5 * 10^4`
  * `1 <= m * n <= 5 * 10^4`
  * `0 <= grid[i][j] <= 100`
  * `1 <= k <= 50`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1.java`](./Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1.java)

```java
import java.util.*;

public class Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1 {

    private static final int MOD = 1000000007;

    public int numberOfPaths(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;

        long[][][] dp = new long[m + 1][n + 1][k];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 1 && j == 1) {
                    dp[i][j][grid[0][0] % k] = 1;
                    continue;
                }

                int value = grid[i - 1][j - 1] % k;
                for (int r = 0; r < k; r++) {
                    int prevMod = (r - value + k) % k;
                    dp[i][j][r] =
                        (dp[i - 1][j][prevMod] + dp[i][j - 1][prevMod]) % MOD;
                }
            }
        }

        return (int) dp[m][n][0];
    }
}
```

### 💡 Approach 2: ✅ BEATS 💯 ✅ ⚡ C, C++, JAVA, PYTHON, JAVASCRIPT ⚡ — [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2.java`](./Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2.java)

```java
import java.util.*;

public class Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2 {
    private static final int MOD = (int) 1e9 + 7;

    public int numberOfPaths(int[][] grid, int k) {
        int m = grid.length, n = grid[0].length;
        int[][] prev = new int[n][k];
        int[][] curr = new int[n][k];

        int sum = 0;
        for (int j = 0; j < n; j++) {
            sum = (sum + grid[0][j]) % k;
            prev[j][sum] = 1;
        }

        sum = grid[0][0] % k;

        for (int i = 1; i < m; i++) {
            sum = (sum + grid[i][0]) % k;
            Arrays.fill(curr[0], 0);
            curr[0][sum] = 1;

            for (int j = 1; j < n; j++) {
                Arrays.fill(curr[j], 0);
                int val = grid[i][j];

                for (int r = 0; r < k; r++) {
                    int nr = (r + val) % k;
                    curr[j][nr] = (prev[j][r] + curr[j - 1][r]) % MOD;
                }
            }

            int[][] tmp = prev;
            prev = curr;
            curr = tmp;
        }

        return prev[n - 1][0];
    }
}
```

### 💡 Approach 3: From Recursion to 3D DP: A Beginner’s Visual Guide (with Images) — [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3.java`](./Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3.java)

#### 📝 Explanation

**Intuition**

- **Since the problem asks for the number of all possible paths from the top-left to the bottom-right, the most natural thought is:**
    - “Let me explore every path by moving down and right.”

- **If you imagine standing at `(0, 0)`, every move gives you two choices:**
    - go down
    - go right

- **If you draw this out, you form a state-space tree:**
    - The root is `(0, 0) `with initial sum 0.
    - Every node branches into two children:
        - one representing a down move
        - one representing a right move
    - Each node in this tree stores:
        - your current grid position `(i, j)`
        - the accumulated path sum so far

    - The leaves of the tree represent reaching `(m-1, n-1)` via some path.

- **If you were to expand the full tree:**
    - it potentially contains an exponential number of nodes,
    - because each path choice branches into two more,
    - which is why raw recursion would be too slow.

- **But while drawing this tree, one important observation becomes obvious:**
    - multiple branches reach the same `(i, j)` cell with different sums.

- **Instead of remembering the entire sum, what we really care about is the remainder when divided by k, because the final check is “is the total divisible by k?”.**
    - If two different paths reach `(i, j)` with the same remainder, their future behavior (towards forming divisible sums) is identical.

- **So the unique state in our problem is completely described by:**
    - `(i, j, remainder)`.

- **This transforms the state-space tree (which was exponential) into a 3-dimensional DP table:**
    - dimension 1 = row index `i`
    - dimension 2 = column index `j`
    - dimension 3 = remainder in `[0 … k-1]`

- **Now**:
    - each node of the recursion tree maps to a cell inside this DP cube,
    - instead of recomputing branches, we reuse results,
    - turning exponential recursion into polynomial DP.

**Approach**

- Visualize a function `solve(i, j, rem)` meaning:
    - “How many valid paths start from `(i, j)` such that the current remainder equals rem?”
- The flow becomes:
    - add the value of the current cell to the remainder
    - try to move down
    - try to move right
    - sum both ways
- Base case:
    - if out of bounds → return 0
    - if at bottom-right:
        - if the final remainder is 0 → this path is valid
        - otherwise → invalid

- Memoization:
    - we cache results in `dp[i][j][rem]`
    - using Integer[][][] instead of int[][][] helps because:
        - Integer can be null
        - we can check if`(dp[i][j][rem] != null)` to know if the state is computed or not
        - with int, we would have to pick some artificial marker value, which is messy

- Transition analogy:
    - Think of the DP cube as stacked layers of 2D grids.
    - Each layer corresponds to a remainder value.
    - From a position `(i, j, rem)`:
        - you stand on a cell in some layer
        - when you add the current cell value, you “jump” to another layer (determined by the new remainder)
        - from there, you move either down or right in that layer

- It feels like:
    - a building with `k` floors (each floor = one remainder layer)
    - each cell of the grid exists on every floor
    - adding a value teleports you to a different floor
    - down/right movement stays in the same “new” floor
- `code`
**Complexity**

- **Time complexity:**
    - Each state (i, j, rem) is computed once.
    - There are m * n * k possible states.
    - Each state performs O(1) work (two transitions: down and right).
    - So the time complexity is `O(m*n*k)`.

- **Space complexity:**
    - full 3D DP array of size m * n * k.
    - space complexity is `O(m*n*k)`.
    - The recursive version additionally uses O(m+n) stack space for the depth of recursion, which is bounded by the path length, but the dominating term remains m*n*k

**Tabulation Approach (Bottom-Up)**

- Once the recursion + memoization structure is clear, converting to tabulation is straightforward.
- Instead of starting from `(0,0)` and branching forward, we start from the destination `(m-1,n-1)` and fill the DP cube backward.
- Interpretation of `dp[i][j][rem]` remains the same:
    - “How many ways to start at `(i, j)` with remainder rem and end with total divisible by k.”

- Base initialization:
    - At `(m-1, n-1)`:
        - let `lastVal = grid[m-1][n-1] % k`
        - we need the incoming remainder to be` (k - lastVal) % k`
        - that’s exactly 1 valid path

- Transition:
    - For each `(i, j, rem)` we compute:
        - `newRem = (rem + grid[i][j]) % k`
        - we try going down
        - we try going right
        - combine the counts
- Flow direction:
    - We fill the DP cube from bottom-right toward top-left
    - For each cell, for each remainder, we compute dp values

_Explanation source: [original post](https://leetcode.com/problems/paths-in-matrix-whose-sum-is-divisible-by-k/solutions/7375155/)_

```java
import java.util.*;

public class Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3 {
    int m,n,k;
    final int mod= 1_000_000_007;
    /*NOTE: (a+b)%k == ((a%k)+(b%k))%k; */
    Integer dp[][][];

    public boolean isValid(int i, int j){
        return i>=0 && i<m && j>=0 && j<n;
    }

    public int numberOfPaths(int[][] grid, int k) {
        m=grid.length;
        n=grid[0].length;
        this.k=k;
        dp= new Integer[m][n][k];
        return solve(0,0,0,grid);   
    }

    public int solve(int i, int j, int sum, int grid[][]){
        if(!isValid(i,j)) return 0;
        
        sum=(sum+grid[i][j])%k;

        if(i==m-1 && j==n-1) {
            return sum%k==0?1:0;
        }
        if(dp[i][j][sum]!=null) return dp[i][j][sum]%mod;
       
        int down=solve(i+1,j,sum,grid);
        int right=solve(i,j+1,sum,grid);

        return dp[i][j][sum]=(down+right)%mod;
    }

}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k/java/Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1Test.java)
- [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k/java/Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2Test.java)
- [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k/java/Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
