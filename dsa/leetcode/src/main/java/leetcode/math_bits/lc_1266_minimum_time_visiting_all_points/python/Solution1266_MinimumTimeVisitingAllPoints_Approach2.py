# Problem: Minimum Time Visiting All Points
# Approach: Simple Graph Digram
# Source: https://leetcode.com/problems/minimum-time-visiting-all-points/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1266_MinimumTimeVisitingAllPoints_Approach2:
    def minTimeToVisitAllPoints(self, p: List[List[int]]) -> int:
        Ans = 0
        for i in range(1, len(p)):
            Ans += max(
                abs(p[i][0] - p[i - 1][0]),
                abs(p[i][1] - p[i - 1][1])
            )
        return Ans
