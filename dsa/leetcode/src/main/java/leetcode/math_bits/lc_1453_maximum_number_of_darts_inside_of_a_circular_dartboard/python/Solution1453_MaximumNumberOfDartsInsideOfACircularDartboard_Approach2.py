# Problem: Maximum Number of Darts Inside of a Circular Dartboard
# Approach: ✅ EASY || PYTHON || SOLUTION || Beginner Friendly🔥🔥🔥
# Source: https://leetcode.com/problems/maximum-number-of-darts-inside-of-a-circular-dartboard/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import math

class Solution1453_MaximumNumberOfDartsInsideOfACircularDartboard_Approach2:
    def numPoints(self, darts: List[List[int]], r: int) -> int:
        def distance(p1, p2):
            return math.sqrt((p1[0] - p2[0]) ** 2 + (p1[1] - p2[1]) ** 2)

        def count_darts_in_circle(cx, cy):
            return sum(distance((cx, cy), (x, y)) <= r for x, y in darts)

        max_darts = 0
        n = len(darts)

        for i in range(n):
            for j in range(i + 1, n):
                p1, p2 = darts[i], darts[j]
                dist = distance(p1, p2)

                if dist > 2 * r:
                    continue

                mid_x = (p1[0] + p2[0]) / 2
                mid_y = (p1[1] + p2[1]) / 2

                half_dist = dist / 2
                h = math.sqrt(r**2 - half_dist**2)

                dx = p2[1] - p1[1]
                dy = p1[0] - p2[0]

                norm = math.sqrt(dx ** 2 + dy ** 2)
                dx /= norm
                dy /= norm

                cx1 = mid_x + h * dx
                cy1 = mid_y + h * dy
                cx2 = mid_x - h * dx
                cy2 = mid_y - h * dy

                max_darts = max(max_darts, count_darts_in_circle(cx1, cy1))
                max_darts = max(max_darts, count_darts_in_circle(cx2, cy2))

        for p in darts:
            max_darts = max(max_darts, count_darts_in_circle(p[0], p[1]))

        return max_darts
