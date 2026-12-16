# Problem: Minimum Time to Break Locks I
# Approach: Python3 || 8 lines, mask and recursion  || T/S: 93% / 51%
# Source: https://leetcode.com/problems/minimum-time-to-break-locks-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3376_MinimumTimeToBreakLocksI_Approach1:
    def findMinimumTime(self, strength: List[int], k: int, x = 1) -> int:

        @lru_cache(None)
        def minTime(x: int, mask: int, mn = inf)-> int:

            if mask.bit_count() == n: return 0

            time = []

            for i, s in enumerate(strength):
                if mask & (1 << i): continue

                time.append(ceil(s / x) + minTime(x + k, mask | (1 << i)))

            return min(time)


        n = len(strength)

        return minTime(x, 0)
