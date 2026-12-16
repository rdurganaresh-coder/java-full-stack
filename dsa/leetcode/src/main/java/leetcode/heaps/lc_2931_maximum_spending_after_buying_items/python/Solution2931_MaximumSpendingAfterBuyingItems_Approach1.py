# Problem: Maximum Spending After Buying Items
# Approach: Matrix + Simulation [EXPLAINED]
# Source: https://leetcode.com/problems/maximum-spending-after-buying-items/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2931_MaximumSpendingAfterBuyingItems_Approach1:
    def maxSpending(self, values):
        n, m = len(values), len(values[0])
        ans = 0
        indexes = [m - 1] * n

        for i in range(n * m):
            min_value, min_index = min((values[k][indexes[k]], k) for k in range(n) if indexes[k] >= 0)
            ans += (i + 1) * min_value
            indexes[min_index] -= 1

        return ans
