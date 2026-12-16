[← Back to Dynamic Programming](../../README.md)

# 🧩 #64 — Minimum Path Sum (Python)

## 📖 Problem Statement

Given a `m x n` `grid` filled with non-negative numbers, find a path from top left to bottom right, which minimizes the sum of all numbers along its path.

**Note:** You can only move either down or right at any point in time.

**Example 1:**

![](../java/images/lc_0064_minimum_path_sum_img1.jpg)
    
    
    **Input:** grid = [[1,3,1],[1,5,1],[4,2,1]]
    **Output:** 7
    **Explanation:** Because the path 1 → 3 → 1 → 1 → 1 minimizes the sum.
    

**Example 2:**
    
    
    **Input:** grid = [[1,2,3],[4,5,6]]
    **Output:** 12
    

**Constraints:**

  * `m == grid.length`
  * `n == grid[i].length`
  * `1 <= m, n <= 200`
  * `0 <= grid[i][j] <= 200`

---

## 🐍 Python Solutions

**Python tests:** [`Solution0064_MinimumPathSum_test.py`](../../../../../../test/python/dp/lc_0064_minimum_path_sum/Solution0064_MinimumPathSum_test.py)

### 🐍 Python 1: NeetCode Python — [`Solution0064_MinimumPathSum.py`](./Solution0064_MinimumPathSum.py)

```python
class Solution0064_MinimumPathSum:
    def minPathSum(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        prev = [float("inf")] * n
        prev[-1] = 0

        for row in range(m - 1, -1, -1):
            dp = [float("inf")] * n
            for col in range(n - 1, -1, -1):
                if col < n - 1:
                    dp[col] = min(dp[col], dp[col + 1])
                dp[col] = min(dp[col], prev[col]) + grid[row][col]
            prev = dp

        return prev[0]
```
