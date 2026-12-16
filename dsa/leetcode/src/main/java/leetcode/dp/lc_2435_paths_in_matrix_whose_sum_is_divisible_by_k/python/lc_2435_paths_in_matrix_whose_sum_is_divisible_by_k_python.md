[← Back to Dynamic Programming](../../README.md)

# 🧩 #2435 — Paths in Matrix Whose Sum Is Divisible by K (Python)

## 📖 Problem Statement

You are given a **0-indexed** `m x n` integer matrix `grid` and an integer `k`. You are currently at position `(0, 0)` and you want to reach position `(m - 1, n - 1)` moving only **down** or **right**.

Return _the number of paths where the sum of the elements on the path is divisible by_`k`. Since the answer may be very large, return it **modulo** `10^9 + 7`.

**Example 1:**

![](../java/images/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k_img1.png)
    
    
    **Input:** grid = [[5,2,4],[3,0,5],[0,7,2]], k = 3
    **Output:** 2
    **Explanation:** There are two paths where the sum of the elements on the path is divisible by k.
    The first path highlighted in red has a sum of 5 + 2 + 4 + 5 + 2 = 18 which is divisible by 3.
    The second path highlighted in blue has a sum of 5 + 3 + 0 + 5 + 2 = 15 which is divisible by 3.
    

**Example 2:**

![](../java/images/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k_img2.png)
    
    
    **Input:** grid = [[0,0]], k = 5
    **Output:** 1
    **Explanation:** The path highlighted in red has a sum of 0 + 0 = 0 which is divisible by 5.
    

**Example 3:**

![](../java/images/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k_img3.png)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1_test.py`](../../../../../../test/python/dp/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k/Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1_test.py) · [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2_test.py`](../../../../../../test/python/dp/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k/Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2_test.py) · [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3_test.py`](../../../../../../test/python/dp/lc_2435_paths_in_matrix_whose_sum_is_divisible_by_k/Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1.py`](./Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1.py)

```python
class Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach1:
    def numberOfPaths(self, grid: List[List[int]], k: int) -> int:
        MOD = 10**9 + 7
        m, n = len(grid), len(grid[0])

        dp = [[[0] * k for _ in range(n + 1)] for _ in range(m + 1)]

        for i in range(1, m + 1):
            for j in range(1, n + 1):
                if i == 1 and j == 1:
                    dp[i][j][grid[0][0] % k] = 1
                    continue

                value = grid[i - 1][j - 1] % k
                for r in range(k):
                    prev_mod = (r - value + k) % k
                    dp[i][j][r] = (
                        dp[i - 1][j][prev_mod] + dp[i][j - 1][prev_mod]
                    ) % MOD

        return dp[m][n][0]
```

### 🐍 Python 2: ✅ BEATS 💯 ✅ ⚡ C, C++, JAVA, PYTHON, JAVASCRIPT ⚡ — [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2.py`](./Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2.py)

```python
class Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach2(object):
    def numberOfPaths(self, grid, k):
        MOD = 10**9 + 7
        m, n = len(grid), len(grid[0])

        prev = [[0]*k for _ in range(n)]
        curr = [[0]*k for _ in range(n)]

        s = 0
        for j in range(n):
            s = (s + grid[0][j]) % k
            prev[j][s] = 1

        s = grid[0][0] % k

        for i in range(1, m):
            s = (s + grid[i][0]) % k
            curr[0] = [0]*k
            curr[0][s] = 1

            for j in range(1, n):
                curr[j] = [0]*k
                val = grid[i][j]
                for r in range(k):
                    nr = (r + val) % k
                    curr[j][nr] = (prev[j][r] + curr[j - 1][r]) % MOD

            prev, curr = curr, prev

        return prev[n - 1][0]
```

### 🐍 Python 3: Paths in Matrix Whose Sum Is Divisible by K  - c0dewithd — [`Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3.py`](./Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3.py)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Instead of tracking the exact sum for every path (which becomes huge), we only need the remainder when divided by k.

💡 Why?
If you know the sum so far has remainder r (sum % k = r), and you add a new value v, the new remainder becomes:

So for every cell, we don’t store full sums — only how many paths reach this cell with each remainder (0 to k-1).
**Approach**

<!-- Describe your approach to solving the problem. -->
We use Dynamic Programming (DP):

**Define:**

**DP Transition**

To reach (i,j), you can come from:

- (i-1, j) → from top
- (i, j-1) → from left

For each remainder r_prev in previous cell:

**Base Case**

At the starting cell:

**Final Answer**

**VISUAL REPRESENTATION**

**Suppose:**

**Step 1 — Start**

At (0,0) = 1

**Step 2 — First row**

Move right → add 2

**Step 3 — First column**

Move down from start → add 3

**Step 4 — Final cell (1,1) = 4**

There are 2 ways to reach it:

Count of remainders:

🟢 Final answer = dp[1][1][0] = 0
(No path sum is divisible by 3)
**Complexity**

- Time complexity: O(m × n × k) — for each cell we update k remainders
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(m × n × k) (3-D DP)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/paths-in-matrix-whose-sum-is-divisible-by-k/solutions/7374702/)_

```python
class Solution2435_PathsInMatrixWhoseSumIsDivisibleByK_Approach3:
  def numberOfPaths(self, grid: list[list[int]], k: int) -> int:
    MOD = 1_000_000_007
    m = len(grid)
    n = len(grid[0])
    # dp[i][j][sum] := the number of paths to (i, j), where the sum / k == sum
    dp = [[[0] * k for j in range(n)] for i in range(m)]
    dp[0][0][grid[0][0] % k] = 1

    for i in range(m):
      for j in range(n):
        for summ in range(k):
          newSum = (summ + grid[i][j]) % k
          if i > 0:
            dp[i][j][newSum] += dp[i - 1][j][summ]
          if j > 0:
            dp[i][j][newSum] += dp[i][j - 1][summ]
          dp[i][j][newSum] %= MOD

    return dp[m - 1][n - 1][0]
```
