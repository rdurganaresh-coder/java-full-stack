# Problem: Max Increase to Keep City Skyline
# Approach: Simple observation and implementation | Beats 100% 💯 | All language Codes✅
# Source: https://leetcode.com/problems/max-increase-to-keep-city-skyline/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0807_MaxIncreaseToKeepCitySkyline_Approach2:
    def maxIncreaseKeepingSkyline(self, grid):
        n = len(grid)
        row_max = [max(row) for row in grid]
        col_max = [max(grid[i][j] for i in range(n)) for j in range(n)]

        total_increase = 0
        for i in range(n):
            for j in range(n):
                increase = min(row_max[i], col_max[j]) - grid[i][j]
                total_increase += increase
        return total_increase
