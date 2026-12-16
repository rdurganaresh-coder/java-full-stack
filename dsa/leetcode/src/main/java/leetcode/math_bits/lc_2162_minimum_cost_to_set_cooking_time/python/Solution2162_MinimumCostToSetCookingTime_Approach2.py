# Problem: Minimum Cost to Set Cooking Time
# Approach: [Python] 2 cases. No inf. No nested function
# Source: https://leetcode.com/problems/minimum-cost-to-set-cooking-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2162_MinimumCostToSetCookingTime_Approach2:
    def minCostSetTime(self, startAt: int, moveCost: int, pushCost: int, targetSeconds: int) -> int:        
        min_cost: int | None = None
        minutes = targetSeconds // 60
        seconds = targetSeconds % 60
        for m, s in [(minutes, seconds), (minutes-1, seconds+60)]:
            if m < 0 or m > 99 or s < 0 or s > 99:
                continue
            cost = 0
            cur_d = startAt
            pushed = False
            for d in [m // 10, m % 10, s // 10, s % 10]:
                if d == 0 and not pushed:
                    continue
                if d != cur_d:
                    cost += moveCost
                    cur_d = d
                cost += pushCost
                pushed = True

            if min_cost is None or min_cost > cost:
                min_cost = cost

        return min_cost
