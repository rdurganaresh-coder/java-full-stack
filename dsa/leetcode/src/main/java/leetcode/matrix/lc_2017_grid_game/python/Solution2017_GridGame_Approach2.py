# Problem: Grid Game
# Approach:  🔥 Top/Bottom Sum 🚫 No Suffix
# Source: https://leetcode.com/problems/grid-game/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2017_GridGame_Approach2:
    def gridGame(self, grid: List[List[int]]) -> int:
        min_result = float('inf')
        row1_sum = sum(grid[0])
        row2_sum = 0

        for i in range(len(grid[0])):
            row1_sum -= grid[0][i]
            min_result = min(min_result, max(row1_sum, row2_sum))
            row2_sum += grid[1][i]

        return min_result
