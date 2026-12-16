# Problem: Sort Matrix by Diagonals
# Approach: Sort Matrix | Most Efficient | Java | C++ | C | C# |Python3 | Go | JS | TS
# Source: https://leetcode.com/problems/sort-matrix-by-diagonals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3446_SortMatrixByDiagonals_Approach2:
    def sortMatrix(self, grid: List[List[int]]) -> List[List[int]]:
        import heapq
        n, m = len(grid), len(grid[0])
        diags = {}

        for i in range(n):
            for j in range(m):
                key = i - j
                if key not in diags: diags[key] = []
                if key < 0: heapq.heappush(diags[key], grid[i][j])
                else: heapq.heappush(diags[key], -grid[i][j])

        for i in range(n):
            for j in range(m):
                key = i - j
                if key < 0: grid[i][j] = heapq.heappop(diags[key])
                else: grid[i][j] = -heapq.heappop(diags[key])
        return grid
