# Problem: Minimum Skips to Arrive at Meeting On Time
# Approach: Making the DP work on floating point numbers
# Source: https://leetcode.com/problems/minimum-skips-to-arrive-at-meeting-on-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach1:
    def minSkips(self, dist: List[int], speed: int, hoursBefore: int) -> int:
        eps = 1e-9
        n = len(dist)

        @cache
        def DP(i, skips_used):
            if i < 0:
                return 0

            if skips_used < 0:
                return inf

            travel_time = dist[i] / speed

            use_skip = DP(i - 1, skips_used - 1)
            no_skip = ceil(DP(i - 1, skips_used) - eps)

            return min(use_skip, no_skip) + travel_time

        for skips_used in range(n + 1):
            if DP(n - 1, skips_used) <= hoursBefore + eps:
                return skips_used

        return -1
