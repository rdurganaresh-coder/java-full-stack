# Problem: Two Furthest Houses With Different Colors
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/two-furthest-houses-with-different-colors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2078_TwoFurthestHousesWithDifferentColors_Approach2:
    def maxDistance(self, colors: List[int]) -> int:
        ans = 0
        n = len(colors)
        for i in range(n - 1):
            if colors[i] != colors[n - 1]:
                ans = max(ans, i, n - 1 - i)
        return ans
