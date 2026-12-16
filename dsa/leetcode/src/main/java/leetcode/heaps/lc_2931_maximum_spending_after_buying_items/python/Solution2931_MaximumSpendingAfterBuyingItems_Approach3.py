# Problem: Maximum Spending After Buying Items
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/maximum-spending-after-buying-items/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq

class Solution2931_MaximumSpendingAfterBuyingItems_Approach3:
    def maxSpending(self, values: list[list[int]]) -> int:
        m, n = len(values), len(values[0])
        rAvail = [n - 1] * m #rightmost availability
        heap = []
        for i in range(m):
            heapq.heappush(heap, (values[i][rAvail[i]], i))
        money = 0
        for day in range(1, m * n + 1):
            val, i = heapq.heappop(heap)
            money += val * day
            rAvail[i] -= 1
            if rAvail[i] >= 0:
                heapq.heappush(heap, (values[i][rAvail[i]], i))
        return money
