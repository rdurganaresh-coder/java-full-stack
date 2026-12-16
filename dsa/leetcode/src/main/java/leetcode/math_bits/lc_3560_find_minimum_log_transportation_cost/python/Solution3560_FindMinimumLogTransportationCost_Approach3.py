# Problem: Find Minimum Log Transportation Cost
# Approach: ✅ Beats 100% with O(1) Time and Space Complexity
# Source: https://leetcode.com/problems/find-minimum-log-transportation-cost/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3560_FindMinimumLogTransportationCost_Approach3:
    def minCuttingCost(self, n: int, m: int, k: int) -> int:
        cost = 0

        if n > k:
            parts = n // k
            leftover = n - parts * k
            cost += int(k ** parts) * max(1, leftover)

        if m > k:
            parts = m // k
            leftover = m - parts * k
            cost += int(k ** parts) * max(1, leftover)

        return cost
