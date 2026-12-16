# Problem: Minimum Number of Visited Cells in a Grid
# Approach: DP/Heap O(mn log(m + n)) Time, O(mn) Space
# Source: https://leetcode.com/problems/minimum-number-of-visited-cells-in-a-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from heapq import *
from math import inf

class Solution2617_MinimumNumberOfVisitedCellsInAGrid:
    def minimumVisitedCells(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        rows = [[] for _ in range(m)]
        rows[0] = [(0, 0)]
        cols = [[] for _ in range(n)]
        cols[0] = [(0, 0)]

        def find_steps(i, j):
            while cols[j] and cols[j][0][1] < i:
                    heappop(cols[j])
            while rows[i] and rows[i][0][1] < j:
                    heappop(rows[i])
            steps = inf
            if cols[j]:
                steps = min(steps, cols[j][0][0])
            if rows[i]:
                steps = min(steps, rows[i][0][0])
            return steps + 1

        for i in range(m):
            for j in range(n):
                steps = find_steps(i, j)
                if steps < inf:
                    heappush(cols[j], (steps, i + grid[i][j]))
                    heappush(rows[i], (steps, j + grid[i][j]))

        steps = find_steps(m - 1, n - 1)
        if steps < inf:
            return steps
        else:
            return -1
