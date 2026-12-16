# Problem: Count Cells in Overlapping Horizontal and Vertical Substrings
# Approach: Z - Algo | String matching | Intuitive | TLE + AC
# Source: https://leetcode.com/problems/count-cells-in-overlapping-horizontal-and-vertical-substrings/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3529_CountCellsInOverlappingHorizontalAndVerticalSubstrings_Approach2:
    def countCells(self, grid: List[List[str]], pattern: str) -> int:
        rows, cols = len(grid), len(grid[0])
        k = len(pattern)

        l1 = []
        for l in grid:
            l1.extend(l)
        s1 = ''.join(l1)
        # print(s1)

        l2 = []
        for c in range(cols):
            for r in range(rows):
                l2.append(grid[r][c])
        s2 = ''.join(l2)
        # print(s2)

        def z_algorithm(s):
            n = len(s)
            z = [0] * n
            l = r = 0
            for i in range(1, n):
                if i <= r:
                    z[i] = min(r - i + 1, z[i - l])
                while i + z[i] < n and s[z[i]] == s[i + z[i]]:
                    z[i] += 1
                if i + z[i] - 1 > r:
                    l, r = i, i + z[i] - 1
            return z

        def match(p, t):
            s = p + "$" + t
            z = z_algorithm(s)
            res = []
            for i in range(k + 1, len(s)):
                if z[i] == k:
                    res.append(i - k - 1)
            return res

        m1 = match(pattern, s1)
        m2 = match(pattern, s2)
        # print(m1)
        # print(m2)

        used1 = [[False] * cols for _ in range(rows)]
        used2 = [[False] * cols for _ in range(rows)]

        for x in m1:
            for ind in range(x, x + k):
                r = ind // cols
                c = ind % cols
                used1[r][c] = True

        for x in m2:
            for ind in range(x, x + k):
                c = ind // rows
                r = ind % rows
                used2[r][c] = True

        # for x in used1:print(x)

        return sum(used1[r][c] & used2[r][c] for r in range(rows) for c in range(cols))
