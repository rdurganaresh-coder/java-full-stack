# Problem: Find the Number of Ways to Place People I
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/find-the-number-of-ways-to-place-people-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3025_FindTheNumberOfWaysToPlacePeopleI_Approach2:
    def numberOfPairs(self, points: List[List[int]]) -> int:
        # Sort points by x ascending, and for ties by y descending
        points.sort(key=lambda p: (p[0], -p[1]))

        n = len(points)
        ans = 0

        # For each left point
        for i in range(n - 1):
            pi2 = points[i][1]
            min_h = float("-inf")

            # Scan right-side points
            for j in range(i + 1, n):
                if points[j][1] > min_h and points[j][1] <= pi2:
                    ans += 1
                    min_h = points[j][1]

        return ans
