# Problem: Minimum Cost to Connect Two Groups of Points
# Approach: Python (Simple DP)
# Source: https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach2:
    def connectTwoGroups(self, cost):
        m, n = len(cost), len(cost[0])

        ans = [min(i) for i in zip(*cost)]

        @lru_cache(None)
        def function(i,mask):
            if i == m:
                return sum(ans[j] for j in range(n) if not ((mask>>j)&1))

            return min(cost[i][j] + function(i+1,mask|(1<<j)) for j in range(n))

        return function(0,0)
