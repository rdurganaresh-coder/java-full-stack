# Problem: Count Lattice Points Inside a Circle
# Approach: Most Optimal Solution (Runtime: 26ms | Beats 99.48%, Memory: 20.35MB | Beats 84.90%)
# Source: https://leetcode.com/problems/count-lattice-points-inside-a-circle/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2249_CountLatticePointsInsideACircle_Approach2:
    def countLatticePoints(self, circles: List[List[int]]) -> int:
        intervals = defaultdict(list)
        for x, y, r in circles:
            for dy in range(-r, r + 1):
                dx = math.floor(math.sqrt(r * r - dy * dy))
                intervals[y + dy].append((x - dx, x + dx))

        ans = sum(self.countPoints(xpoints) for xpoints in intervals.values())

        return ans

    def countPoints(self, intervals: list[tuple[int, int]]) -> int:
        points = 0
        prv = -inf
        for s, e in sorted(intervals):
            if prv >= s:
                points += max(0, e - prv)
                prv = max(prv, e)
            else:
                points += e - s + 1
                prv = e

        return points
