# Problem: Buy Two Chocolates
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/buy-two-chocolates/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2706_BuyTwoChocolates_Approach3:
    def buyChoco(self, prices: List[int], money: int) -> int:
        prices.sort()
        min_cost = prices[0] + prices[1]

        if min_cost <= money:
            return money - min_cost
        return money
