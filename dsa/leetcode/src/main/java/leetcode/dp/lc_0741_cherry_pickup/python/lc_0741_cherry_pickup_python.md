[← Back to Dynamic Programming](../../README.md)

# 🧩 #741 — Cherry Pickup (Python)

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

![](../java/images/lc_0741_cherry_pickup_img1.jpg)
    
    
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

## 🐍 Python Solutions

**Python tests:** [`Solution0741_CherryPickup_Approach1_test.py`](../../../../../../test/python/dp/lc_0741_cherry_pickup/Solution0741_CherryPickup_Approach1_test.py) · [`Solution0741_CherryPickup_Approach2_test.py`](../../../../../../test/python/dp/lc_0741_cherry_pickup/Solution0741_CherryPickup_Approach2_test.py) · [`Solution0741_CherryPickup_Approach3_test.py`](../../../../../../test/python/dp/lc_0741_cherry_pickup/Solution0741_CherryPickup_Approach3_test.py)

### 🐍 Python 1: Official Editorial #1 — [`Solution0741_CherryPickup_Approach1.py`](./Solution0741_CherryPickup_Approach1.py)

```python
class Solution0741_CherryPickup_Approach1(object):
    def cherryPickup(self, grid):
        def bestpath(grid):
            N = len(grid)
            NINF = float('-inf')
            dp = [[NINF] * N for _ in xrange(N)]
            dp[-1][-1] = grid[-1][-1]
            for i in xrange(N - 1, -1, -1):
                for j in xrange(N - 1, -1, -1):
                    if grid[i][j] >= 0 and (i != N - 1 or j != N - 1):
                        dp[i][j] = max(dp[i + 1][j] if i+1 < N else NINF,
                                       dp[i][j + 1] if j+1 < N else NINF)
                        dp[i][j] += grid[i][j]

            if dp[0][0] < 0:
                return None
            ans = [(0, 0)]
            i = j = 0
            while i != N - 1 or j != N - 1:
                if j + 1 == N or i+1 < N and dp[i + 1][j] >= dp[i][j + 1]:
                    i += 1
                else:
                    j += 1
                ans.append((i, j))
            return ans

        ans = 0
        path = bestpath(grid)
        if path is None:
            return 0

        for i, j in path:
            ans += grid[i][j]
            grid[i][j] = 0

        for i, j in bestpath(grid):
            ans += grid[i][j]

        return ans
```

### 🐍 Python 2: Official Editorial #2 — [`Solution0741_CherryPickup_Approach2.py`](./Solution0741_CherryPickup_Approach2.py)

```python
class Solution0741_CherryPickup_Approach2(object):
    def cherryPickup(self, grid):
        N = len(grid)
        memo = [[[None] * N for _1 in xrange(N)] for _2 in xrange(N)]
        def dp(r1, c1, c2):
            r2 = r1 + c1 - c2
            if (N == r1 or N == r2 or N == c1 or N == c2 or
                    grid[r1][c1] == -1 or grid[r2][c2] == -1):
                return float('-inf')
            elif r1 == c1 == N-1:
                return grid[r1][c1]
            elif memo[r1][c1][c2] is not None:
                return memo[r1][c1][c2]
            else:
                ans = grid[r1][c1] + (c1 != c2) * grid[r2][c2]
                ans += max(dp(r1, c1 + 1, c2 + 1), dp(r1 + 1, c1, c2 + 1),
                           dp(r1, c1 + 1, c2), dp(r1 + 1, c1, c2))

            memo[r1][c1][c2] = ans
            return ans

        return max(0, dp(0, 0, 0))
```

### 🐍 Python 3: Official Editorial #3 — [`Solution0741_CherryPickup_Approach3.py`](./Solution0741_CherryPickup_Approach3.py)

```python
class Solution0741_CherryPickup_Approach3(object):
    def cherryPickup(self, grid):
        N = len(grid)
        dp = [[float('-inf')] * N for _ in xrange(N)]
        dp[0][0] = grid[0][0]
        for t in xrange(1, 2 * N - 1):
            dp2 = [[float('-inf')] * N for _ in xrange(N)]
            for i in xrange(max(0, t - (N - 1)), min(N - 1, t) + 1):
                for j in xrange(max(0, t - (N - 1)), min(N - 1, t) + 1):
                    if grid[i][t - i] == -1 or grid[j][t - j] == -1:
                        continue
                    val = grid[i][t - i]
                    if i != j:
                        val += grid[j][t - j]
                    dp2[i][j] = max(dp[pi][pj] + val
                                    for pi in (i - 1, i) for pj in (j - 1, j)
                                    if pi >= 0 and pj >= 0)
            dp = dp2
        return max(0, dp[N - 1][N - 1])
```
