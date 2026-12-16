# Problem: Minimum Skips to Arrive at Meeting On Time
# Approach: Python (Simple DP)
# Source: https://leetcode.com/problems/minimum-skips-to-arrive-at-meeting-on-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1883_MinimumSkipsToArriveAtMeetingOnTime_Approach2:
    def minSkips(self, dist, speed, hoursBefore):
        n = len(dist)

        if sum(dist)/speed > hoursBefore:
            return -1 

        @lru_cache(None)
        def function(i,k):
            if i >= n:
                return 0 

            min_val = float("inf")

            if k-1 >= 0:
                min_val = min(min_val,dist[i] + function(i+1,k-1))

            min_val = min(min_val,ceil((function(i+1,k)+dist[i])/speed)*speed)

            return min_val


        for k in range(n+1):
            if function(0,k) <= hoursBefore*speed: return k
