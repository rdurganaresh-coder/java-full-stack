# Problem: Minimum Absolute Difference in Sliding Submatrix
# Approach: Python3 ||  SortedList()       || T/S: 99% / 98%
# Source: https://leetcode.com/problems/minimum-absolute-difference-in-sliding-submatrix/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3567_MinimumAbsoluteDifferenceInSlidingSubmatrix_Approach3:
    def minAbsDiff(self, grid: List[List[int]], k: int) -> List[List[int]]:

        m, n = len(grid) + 1, len(grid[0]) + 1
        ans = [[0] * (n - k) for _ in range(m - k)]
        if k == 1: return ans

        for row in range(m - k):
            subMat = SortedList(chain(*[grid[row + i][:k]       # <-- 1)
                                         for i in range(k)]))

            for col in range(n - k):

                diffs = [b - a for a, b in pairwise(subMat) if a != b]
                ans[row][col] = min(diffs, default = 0)         # <-- 2)

                if col == n - k - 1 : continue

                for i in range(k):
                    subMat.remove(grid[row + i][col])           # <-- 3)
                subMat.update([grid[row + i][col + k] for i in range(k)])

        return ans                                              # <-- 4)
