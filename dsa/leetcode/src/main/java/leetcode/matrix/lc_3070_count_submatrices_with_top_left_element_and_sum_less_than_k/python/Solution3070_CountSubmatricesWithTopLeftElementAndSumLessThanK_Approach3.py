# Problem: Count Submatrices with Top-Left Element and Sum Less Than k
# Approach: 2D Prefix Sum | Begineer Friendly ✨ | with Dry Run 
# Source: https://leetcode.com/problems/count-submatrices-with-top-left-element-and-sum-less-than-k/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Added using AI
class Solution3070_CountSubmatricesWithTopLeftElementAndSumLessThanK_Approach3:
    def countSubmatrices(self, grid: list[list[int]], k: int) -> int:
        m, n = len(grid), len(grid[0])
        ans = 0
        px = [[0] * (n + 1) for _ in range(m + 1)]
        for i in range(m):
            for j in range(n):
                px[i+1][j+1] = grid[i][j] + px[i][j+1] + px[i+1][j] - px[i][j]
                if px[i+1][j+1] <= k:
                    ans += 1
        return ans
