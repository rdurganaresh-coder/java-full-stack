# Problem: Minimum Cost to Set Cooking Time
# Approach: Minimum Cost to Set Cooking Time
# Source: https://leetcode.com/problems/minimum-cost-to-set-cooking-time/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2162_MinimumCostToSetCookingTime_Approach1:
    def minCostSetTime(self, startAt: int, moveCost: int, pushCost: int, targetSeconds: int) -> int:
        def cost(minutes, seconds):
            if not (0 <= minutes < 100 and 0 <= seconds < 100):
                return float("inf")

            digits = f"{minutes:02}{seconds:02}".lstrip("0")
            if not digits:
                digits = "0"

            pos = startAt
            total = 0

            for ch in digits:
                d = int(ch)
                if pos != d:
                    total += moveCost
                    pos = d
                total += pushCost

            return total

        minutes, seconds = divmod(targetSeconds, 60)

        ans = cost(minutes, seconds)

        if minutes > 0:
            ans = min(ans, cost(minutes - 1, seconds + 60))

        return ans
