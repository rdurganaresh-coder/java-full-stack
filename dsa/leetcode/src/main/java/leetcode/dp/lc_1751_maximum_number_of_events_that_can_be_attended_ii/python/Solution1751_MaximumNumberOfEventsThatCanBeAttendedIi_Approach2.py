# Problem: Maximum Number of Events That Can Be Attended II
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-number-of-events-that-can-be-attended-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1751_MaximumNumberOfEventsThatCanBeAttendedIi_Approach2:
    def maxValue(self, events: List[List[int]], k: int) -> int:        
        n = len(events)
        dp = [[0] * (n + 1) for _ in range(k + 1)]
        events.sort()
        starts = [start for start, end, value in events]

        for cur_index in range(n - 1, -1, -1):
            for count in range(1, k + 1):
                next_index = bisect_right(starts, events[cur_index][1])
                dp[count][cur_index] = max(dp[count][cur_index + 1], events[cur_index][2] + dp[count - 1][next_index])

        return dp[k][0]
