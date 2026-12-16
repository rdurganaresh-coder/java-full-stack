# Problem: Min Cost Climbing Stairs
# Approach: NeetCode Python
# Source: https://leetcode.com/problems/min-cost-climbing-stairs/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0746_MinCostClimbingStairs_Approach3:
    def minCostClimbingStairs(self, cost: List[int]) -> int:
        for i in range(len(cost) - 3, -1, -1):
            cost[i] += min(cost[i + 1], cost[i + 2])

        return min(cost[0], cost[1])
