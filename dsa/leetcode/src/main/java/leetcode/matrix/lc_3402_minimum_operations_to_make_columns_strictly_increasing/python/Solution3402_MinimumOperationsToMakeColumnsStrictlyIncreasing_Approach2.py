# Problem: Minimum Operations to Make Columns Strictly Increasing
# Approach: 🪟[C++/Java/Python/JavaScript]✅| ⚡BEST SOLUTION 🗝️| BEATS 💯⌛
# Source: https://leetcode.com/problems/minimum-operations-to-make-columns-strictly-increasing/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3402_MinimumOperationsToMakeColumnsStrictlyIncreasing_Approach2:
    def minimumOperations(self, grid: List[List[int]]) -> int:
        total_ops = 0
        for col in range(len(grid[0])):
            prev_val = -1
            for row in range(len(grid)):
                if grid[row][col] <= prev_val:
                    total_ops += prev_val - grid[row][col] + 1
                    prev_val += 1
                else:
                    prev_val = grid[row][col]
        return total_ops
