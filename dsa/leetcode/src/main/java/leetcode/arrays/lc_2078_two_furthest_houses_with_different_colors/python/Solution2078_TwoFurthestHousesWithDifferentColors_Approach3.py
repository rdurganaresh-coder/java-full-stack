# Problem: Two Furthest Houses With Different Colors
# Approach: Greedy loop-> branchless|beats 100%
# Source: https://leetcode.com/problems/two-furthest-houses-with-different-colors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2078_TwoFurthestHousesWithDifferentColors_Approach3:
    def maxDistance(self, colors: List[int]) -> int:
        n=len(colors)
        c0, cN=colors[0], colors[-1]
        lMax, rMax=0, 0
        for i, c in enumerate(colors):
            if c0!=c: lMax=max(lMax, i)
            if cN!=c: rMax=max(rMax, n-1-i)
        return max(lMax, rMax)
