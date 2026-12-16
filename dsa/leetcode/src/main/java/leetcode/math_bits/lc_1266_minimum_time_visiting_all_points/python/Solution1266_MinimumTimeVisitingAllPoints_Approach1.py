# Problem: Minimum Time Visiting All Points
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-time-visiting-all-points/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1266_MinimumTimeVisitingAllPoints_Approach1:
    def minTimeToVisitAllPoints(self, points: List[List[int]]) -> int:
        ans = 0
        for i in range(len(points) - 1):
            curr_x, curr_y = points[i]
            target_x, target_y = points[i + 1]
            ans += max(abs(target_x - curr_x), abs(target_y - curr_y))

        return ans
