# Problem: Maximum Number of Points with Cost
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-number-of-points-with-cost/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1937_MaximumNumberOfPointsWithCost_Approach2:
    def maxPoints(self, points: List[List[int]]) -> int:
        cols = len(points[0])
        previous_row = [0] * cols

        for row in points:
            # running_max holds the maximum value generated in the previous iteration of each loop
            running_max = 0

            # Left to right pass
            for col in range(cols):
                running_max = max(running_max - 1, previous_row[col])
                previous_row[col] = running_max

            running_max = 0
            # Right to left pass
            for col in range(cols - 1, -1, -1):
                running_max = max(running_max - 1, previous_row[col])
                previous_row[col] = (
                    max(previous_row[col], running_max) + row[col]
                )

        # Find maximum points in the last row
        return max(previous_row)
