# Problem: Count Submatrices with Top-Left Element and Sum Less Than k
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach1:
    def countSubmatrices(self, grid: List[List[int]], k: int) -> int:
        m, n = len(grid), len(grid[0])
        cols = [0] * n
        res = 0

        for i in range(m):
            row_sum = 0
            for j in range(n):
                cols[j] += grid[i][j]
                row_sum += cols[j]
                if row_sum <= k:
                    res += 1

        return res
