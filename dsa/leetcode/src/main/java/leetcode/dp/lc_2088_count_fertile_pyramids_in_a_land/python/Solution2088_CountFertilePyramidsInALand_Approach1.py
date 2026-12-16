# Problem: Count Fertile Pyramids in a Land
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-fertile-pyramids-in-a-land/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2088_CountFertilePyramidsInALand_Approach1:
    def countPyramids(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        f = [[0] * n for _ in range(m)]
        ans = 0

        # Upright pyramids
        for i in range(m - 1, -1, -1):
            for j in range(n):
                if grid[i][j] == 0:
                    f[i][j] = -1
                elif i == m - 1 or j == 0 or j == n - 1:
                    f[i][j] = 0
                else:
                    f[i][j] = (
                        min(f[i + 1][j - 1], f[i + 1][j], f[i + 1][j + 1]) + 1
                    )
                    ans += f[i][j]

        # Inverse pyramids
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0:
                    f[i][j] = -1
                elif i == 0 or j == 0 or j == n - 1:
                    f[i][j] = 0
                else:
                    f[i][j] = (
                        min(f[i - 1][j - 1], f[i - 1][j], f[i - 1][j + 1]) + 1
                    )
                    ans += f[i][j]

        return ans
