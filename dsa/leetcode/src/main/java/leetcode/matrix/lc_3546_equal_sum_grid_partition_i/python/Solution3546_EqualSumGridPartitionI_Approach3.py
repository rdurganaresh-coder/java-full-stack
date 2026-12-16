# Problem: Equal Sum Grid Partition I
# Approach: || ALL LANGUAGE SOLUTION || C++ / Java / Python / Rust / Go / JS / TS / C / C# / kotlin / Swift ||
# Source: https://leetcode.com/problems/equal-sum-grid-partition-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3546_EqualSumGridPartitionI_Approach3:
    def canPartitionGrid(self, grid: List[List[int]]) -> bool:
        m, n = len(grid), len(grid[0])
        total = sum(sum(row) for row in grid)

        if total % 2:
            return False

        target = total // 2
        s = 0

        for i in range(m - 1):
            s += sum(grid[i])
            if s == target:
                return True

        s = 0

        for j in range(n - 1):
            for i in range(m):
                s += grid[i][j]
            if s == target:
                return True

        return False
