# Problem: Minimum Number of Arrows to Burst Balloons
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/minimum-number-of-arrows-to-burst-balloons/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0452_MinimumNumberOfArrowsToBurstBalloons:
    def findMinArrowShots(self, points: List[List[int]]) -> int:
        points.sort()

        res = len(points)
        prev = points[0]
        for i in range(1, len(points)):
            curr = points[i]
            if curr[0] <= prev[1]:
                res -= 1
                prev = [curr[0], min(curr[1], prev[1])]
            else:
                prev = curr
            
        return res
