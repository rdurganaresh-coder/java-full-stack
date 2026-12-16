# Problem: Minimum Cost of Buying Candies With Discount
# Approach: greedy + sorting | video solution available
# Source: https://leetcode.com/problems/minimum-cost-of-buying-candies-with-discount/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2144_MinimumCostOfBuyingCandiesWithDiscount_Approach3:
    def minimumCost(self, cost: List[int]) -> int:
        cost.sort()
        total = 0

        i = len(cost) - 1

        while i >= 0:
            total += cost[i]
            if i - 1 >= 0:
                total += cost[i - 1]

            i -= 3

        return total
