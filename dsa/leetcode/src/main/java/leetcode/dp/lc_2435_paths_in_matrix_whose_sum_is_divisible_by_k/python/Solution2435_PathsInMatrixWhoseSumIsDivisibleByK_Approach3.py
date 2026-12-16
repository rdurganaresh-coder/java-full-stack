# Problem: Paths in Matrix Whose Sum Is Divisible by K
# Approach: Paths in Matrix Whose Sum Is Divisible by K  - c0dewithd
# Source: https://leetcode.com/problems/paths-in-matrix-whose-sum-is-divisible-by-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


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
