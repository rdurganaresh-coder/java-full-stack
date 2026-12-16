# Problem: Maximum Spending After Buying Items
# Approach: Python Heap + Greedy
# Source: https://leetcode.com/problems/maximum-spending-after-buying-items/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2931_MaximumSpendingAfterBuyingItems_Approach2:
    def maxSpending(self, values: List[List[int]]) -> int:
        m, n = len(values), len(values[0])
        heap = [(values[i].pop(), i) for i in range(m)]
        heapify(heap)

        res = 0
        for d in range(1, m * n + 1):
            value, idx = heappop(heap)
            res += value * d
            if len(values[idx]) > 0:
                heappush(heap, (values[idx].pop(), idx))
        return res
