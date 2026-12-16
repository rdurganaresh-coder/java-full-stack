# Problem: Minimum Cost to Reach Every Position
# Approach: 🌟 Simplest Solution For Beginners 💯🔥🗿
# Source: https://leetcode.com/problems/minimum-cost-to-reach-every-position/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3502_MinimumCostToReachEveryPosition_Approach3:
    def minCosts(self, cost: List[int]) -> List[int]:
        for i in range(1, len(cost)):
            if cost[i] > cost[i - 1]:
                cost[i] = cost[i - 1]
        return cost
