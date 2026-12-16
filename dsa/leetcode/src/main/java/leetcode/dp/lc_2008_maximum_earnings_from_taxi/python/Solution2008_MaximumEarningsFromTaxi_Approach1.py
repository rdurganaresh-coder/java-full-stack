# Problem: Maximum Earnings From Taxi
# Approach: Python - Longest Path in DAG, Simple Solution
# Source: https://leetcode.com/problems/maximum-earnings-from-taxi/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2008_MaximumEarningsFromTaxi_Approach1:
    def maxTaxiEarnings(self, n: int, rides: List[List[int]]) -> int:
        g = defaultdict(list)
        for start, end, tip in rides:
            g[start].append((end, end - start + tip))
        profit = defaultdict(int)
        prev_best = 0
        for u in range(1, n + 1):
            prev_best = max(prev_best, profit[u])
            profit[u] = prev_best
            for v, w in g[u]:
                profit[v] = max(profit[v], profit[u] + w)
        return prev_best
