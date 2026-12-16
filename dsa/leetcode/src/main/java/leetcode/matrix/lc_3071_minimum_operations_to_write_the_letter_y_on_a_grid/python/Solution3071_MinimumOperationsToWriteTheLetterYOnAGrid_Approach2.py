# Problem: Minimum Operations to Write the Letter Y on a Grid
# Approach: Beginner Friendly Python Solution
# Source: https://leetcode.com/problems/minimum-operations-to-write-the-letter-y-on-a-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3071_MinimumOperationsToWriteTheLetterYOnAGrid_Approach2:
    def minimumOperationsToWriteY(self, grid: List[List[int]]) -> int:
        y_count  = {0: 0, 1: 0, 2: 0}
        non_count = {0: 0, 1: 0, 2: 0}

        n = len(grid)
        mid = n // 2

        for r in range(n):
            for c in range(n):
                if r < mid:  # above midpoint
                    if c == r or c == (n - r - 1): #diagonal
                        y_count[grid[r][c]] += 1
                    else:
                        non_count[grid[r][c]] += 1
                else:  # below midpoint     
                    if c == mid: # center column
                        y_count[grid[r][c]] += 1
                    else:
                        non_count[grid[r][c]] += 1

        total_y = 0 
        for key in y_count: 
            total_y += y_count[key] 

        total_others = (n*n)-total_y
        min_ops = float("inf")

        for a in (0, 1, 2): #brute force check all combinations
            for b in (0, 1, 2):
                if a==b:
                    continue
                ops = (total_y - y_count[a]) + (total_others - non_count[b])
                min_ops = min(ops, min_ops)

        return min_ops
