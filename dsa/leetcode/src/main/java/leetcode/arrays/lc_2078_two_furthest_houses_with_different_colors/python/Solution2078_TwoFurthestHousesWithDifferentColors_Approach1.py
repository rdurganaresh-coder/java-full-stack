# Problem: Two Furthest Houses With Different Colors
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/two-furthest-houses-with-different-colors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2078_TwoFurthestHousesWithDifferentColors_Approach1:
    def maxDistance(self, colors: List[int]) -> int:
        n = len(colors)
        res = 0  # the maximum distance between two houses of different colors
        # traverse the indices of two houses and maintain the maximum distance
        for i in range(n):
            for j in range(i + 1, n):
                if colors[i] != colors[j]:
                    res = max(res, j - i)
        return res
