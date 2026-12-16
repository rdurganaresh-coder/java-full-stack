# Problem: Merge Operations for Minimum Travel Time
# Approach: Intuitive -  Top Down DP with Gain O(n*k) (Non AI Slop)
# Source: https://leetcode.com/problems/merge-operations-for-minimum-travel-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from functools import cache
class Solution3538_MergeOperationsForMinimumTravelTime_Approach3:
    def minTravelTime(self, l: int, n: int, k: int, position: List[int], time: List[int]) -> int:
        if k >= n - 2:
            return time[0] * l

        @cache
        def dp(i, m, gain, old_speed, old_pos):
            if i == n:
                if m > 0: return inf
                else: return 0

            if gain != 0:
                gain += time[i]
                return min(
                    old_speed * (position[i] - old_pos) + dp(i+1, m-1, 0, gain, position[i]), # cash out
                    dp(i+1, m-1, gain, old_speed, old_pos) if m - 1 > 0 else inf # continue gain
                )
            else: 
                return min(
                    dp(i+1, m, time[i], old_speed, old_pos) if i > 0 and m > 0 else inf, # start gain (only if we can merge and not at i = 0)
                    old_speed * (position[i] - old_pos) + dp(i+1, m, 0, time[i], position[i]) # don't start gain
                )

        return dp(0, k, 0, time[0], position[0])
