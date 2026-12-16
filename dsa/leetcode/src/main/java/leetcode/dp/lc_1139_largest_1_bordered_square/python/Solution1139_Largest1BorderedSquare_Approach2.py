# Problem: Largest 1-Bordered Square
# Approach: Python3 | Dynamic Programming  Solution🔥🔥🔥
# Source: https://leetcode.com/problems/largest-1-bordered-square/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1139_Largest1BorderedSquare_Approach2:
    def largest1BorderedSquare(self, grid: list[list[int]]) -> int:
        m, n = len(grid), len(grid[0])
        right = [[0] * n for _ in range(m)]
        down = [[0] * n for _ in range(m)]

        for i in range(m-1, -1, -1):
            for j in range(n-1, -1, -1):
                if grid[i][j]:
                    right[i][j] = 1 + (right[i][j+1] if j+1 < n else 0)
                    down[i][j] = 1 + (down[i+1][j] if i+1 < m else 0)

        res = 0
        for i in range(m):
            for j in range(n):
                for s in range(min(right[i][j], down[i][j]), res, -1):
                    if right[i+s-1][j] >= s and down[i][j+s-1] >= s:
                        res = max(res, s)
                        break
        return res * res
