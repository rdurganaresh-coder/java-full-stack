# Problem: Minimum Cost to Connect Two Groups of Points
# Approach: Minimum Cost to Connect Two Groups of Points — Bitmask DP & Bipartite Matching Optimization.
# Source: https://leetcode.com/problems/minimum-cost-to-connect-two-groups-of-points/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1595_MinimumCostToConnectTwoGroupsOfPoints_Approach1:
    def connectTwoGroups(self, cost: List[List[int]]) -> int:
        m, n = len(cost), len(cost[0])
        mn = [min(x) for x in zip(*cost)] # min cost of connecting points in 2nd group 

        @lru_cache(None)
        def fn(i, mask):
            """Return min cost of connecting group1[i:] and group2 represented as mask."""
            if i == m: return sum(mn[j] for j in range(n) if not (mask & (1<<j)))
            return min(cost[i][j] + fn(i+1, mask | 1<<j) for j in range(n))

        return fn(0, 0)
