# Problem: Find the Minimum Area to Cover All Ones I
# Approach: Minimum Area to Cover All Ones | 100% Beat | Efficient |Java | C++ | C | C# | Python3 | JS | TS | Go
# Source: https://leetcode.com/problems/find-the-minimum-area-to-cover-all-ones-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3195_FindTheMinimumAreaToCoverAllOnesI_Approach2:
    def minimumArea(self, grid: List[List[int]]) -> int:
        m, n = len(grid), len(grid[0])
        minRow, maxRow = m, -1
        minCol, maxCol = n, -1

        for i in range(m):
            for j in range(n):
                if grid[i][j] == 1:
                    minRow = min(minRow, i)
                    maxRow = max(maxRow, i)
                    minCol = min(minCol, j)
                    maxCol = max(maxCol, j)

        return (maxRow - minRow + 1) * (maxCol - minCol + 1)
