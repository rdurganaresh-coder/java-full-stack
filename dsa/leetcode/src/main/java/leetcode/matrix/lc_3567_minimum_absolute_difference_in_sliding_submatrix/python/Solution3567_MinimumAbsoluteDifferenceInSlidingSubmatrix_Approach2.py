# Problem: Minimum Absolute Difference in Sliding Submatrix
# Approach: Begineer Friendly ✨ | With Dry Run 
# Source: https://leetcode.com/problems/minimum-absolute-difference-in-sliding-submatrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Added using AI
class Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach2:
    def minAbsDiff(self, grid: list[list[int]], k: int) -> list[list[int]]:
        m, n = len(grid), len(grid[0])
        ans = [[0] * (n - k + 1) for _ in range(m - k + 1)]

        for i in range(m - k + 1):
            for j in range(n - k + 1):
                v = sorted(set(
                    grid[x][y]
                    for x in range(i, i + k)
                    for y in range(j, j + k)
                ))
                if len(v) <= 1:
                    ans[i][j] = 0
                else:
                    ans[i][j] = min(v[p+1] - v[p] for p in range(len(v) - 1))

        return ans
