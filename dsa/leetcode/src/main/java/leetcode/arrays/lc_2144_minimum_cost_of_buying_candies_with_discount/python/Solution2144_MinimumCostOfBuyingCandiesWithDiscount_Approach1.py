# Problem: Minimum Cost of Buying Candies With Discount
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-cost-of-buying-candies-with-discount/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach1:
    def minimumCost(self, cost: List[int]) -> int:
        cost.sort(key=lambda x: -x)
        res = 0
        n = len(cost)
        for i in range(n):
            if i % 3 != 2:
                res += cost[i]
        return res
