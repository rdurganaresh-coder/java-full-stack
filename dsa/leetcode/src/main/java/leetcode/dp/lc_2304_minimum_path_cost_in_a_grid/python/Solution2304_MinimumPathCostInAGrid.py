# Problem: Minimum Path Cost in a Grid
# Approach: DP Solution
# Source: https://leetcode.com/problems/minimum-path-cost-in-a-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2304_MinimumPathCostInAGrid:
    def minPathCost(self, grid: List[List[int]], moveCost: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])

        # dp[r][c] = minimum cost to reach cell (r, c)
        dp = [[float('inf')] * n for _ in range(m)]

        # Base case: first row
        for c in range(n):
            dp[0][c] = grid[0][c]

        # Fill DP table
        for r in range(1, m):
            for c in range(n):
                for k in range(n):
                    prev_val = grid[r-1][k]
                    dp[r][c] = min(
                        dp[r][c],
                        dp[r-1][k] + moveCost[prev_val][c] + grid[r][c]
                    )

        # Answer: minimum cost in last row
        return min(dp[m-1])
