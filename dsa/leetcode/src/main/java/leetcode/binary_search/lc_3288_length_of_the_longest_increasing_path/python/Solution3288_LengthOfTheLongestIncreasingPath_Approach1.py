# Problem: Length of the Longest Increasing Path
# Approach: 🚀 [Java/C++/Python] Clean O(N log N) Point Partitioning & 2D LIS | Russian Doll Technique
# Source: https://leetcode.com/problems/length-of-the-longest-increasing-path/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3288_LengthOfTheLongestIncreasingPath_Approach1:
    def maxPathLength(self, coordinates: List[List[int]], k: int) -> int:
        kx, ky = coordinates[k]
        left = [p for p in coordinates if p[0] < kx and p[1] < ky]
        right = [p for p in coordinates if p[0] > kx and p[1] > ky]

        def get_lis(pts: list[list[int]]) -> int:
            if not pts:
                return 0

            pts.sort(key=lambda p: (p[0], -p[1]))
            tails = []
            for _, y in pts:
                idx = bisect.bisect_left(tails, y)
                if idx == len(tails):
                    tails.append(y)
                else:
                    tails[idx] = y
            return len(tails)

        return 1 + get_lis(left) + get_lis(right)
