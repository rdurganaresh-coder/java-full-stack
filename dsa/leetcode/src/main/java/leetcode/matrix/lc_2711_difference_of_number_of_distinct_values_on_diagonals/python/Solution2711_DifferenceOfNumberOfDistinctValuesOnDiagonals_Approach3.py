# Problem: Difference of Number of Distinct Values on Diagonals
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/difference-of-number-of-distinct-values-on-diagonals/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2711_DifferenceOfNumberOfDistinctValuesOnDiagonals_Approach3:
    def differenceOfDistinctValues(self, grid: list[list[int]]) -> list[list[int]]:
        def helper(x,y):
            pos, val = [], []
            while x < m and y < n:
                pos.append((x,y))
                val.append(grid[x][y])
                x += 1
                y += 1
            l = len(val)
            prefix, suffix = [0]*l, [0]*l
            s = set()
            for t in range(l):
                prefix[t] = len(s)
                s.add(val[t])
            s.clear()
            for t in range(l-1, -1, -1):
                suffix[t] = len(s)
                s.add(val[t])
            for t,(x,y) in enumerate(pos):
                answer[x][y] = abs(prefix[t]-suffix[t])

        m, n = len(grid), len(grid[0])
        answer = [[0]*n for _ in range(m)]
        for j in range(n):
            helper(0,j)
        for i in range(1,m):
            helper(i,0)
        return answer
