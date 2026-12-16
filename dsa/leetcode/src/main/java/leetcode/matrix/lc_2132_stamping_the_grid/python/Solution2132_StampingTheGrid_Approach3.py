# Problem: Stamping the Grid
# Approach: My Solution 
# Source: https://leetcode.com/problems/stamping-the-grid/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2132_StampingTheGrid_Approach3:
    def calculate_prefix_sum(self,grid):
        m, n = len(grid), len(grid[0])
        psum = [[0] * n for _ in range(m)]

        for i in range(m):
            for j in range(n):
                psum[i][j] = grid[i][j]
                if i > 0:
                    psum[i][j] += psum[i - 1][j]
                if j > 0:
                    psum[i][j] += psum[i][j - 1]
                if i > 0 and j > 0:
                    psum[i][j] -= psum[i - 1][j - 1]

        return psum

    def sum_region(self,psum, r1, c1, r2, c2):
        res = psum[r2][c2]
        if r1 > 0:
            res -= psum[r1 - 1][c2]
        if c1 > 0:
            res -= psum[r2][c1 - 1]
        if r1 > 0 and c1 > 0:
            res += psum[r1 - 1][c1 - 1]
        return res

    def possibleToStamp(self,grid, stampHeight, stampWidth):
        m, n = len(grid), len(grid[0])
        psum = self.calculate_prefix_sum(grid)

        # Step 1: Mark valid bottom-right corners where stamp can be placed
        marks = [[0] * n for _ in range(m)]
        for i in range(m - stampHeight + 1):
            for j in range(n - stampWidth + 1):
                r1, c1 = i, j
                r2, c2 = i + stampHeight - 1, j + stampWidth - 1
                if self.sum_region(psum, r1, c1, r2, c2) == 0:
                     marks[r2][c2] = 1  # ✅ top-left, not bottom-right

        # Step 2: Build prefix sum of marks
        cover = self.calculate_prefix_sum(marks)

        # Step 3: Check if every zero cell is covered by at least one stamp
        for i in range(m):
            for j in range(n):
                if grid[i][j] == 0:
                    r1 = i
                    c1 = j
                    r2 = min(m-1, i + stampHeight - 1)
                    c2 = min(n-1, j + stampWidth - 1)
                    if self.sum_region(cover, r1, c1, r2, c2) == 0:
                        return False

        return True
