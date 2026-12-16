# Problem: Maximum Ice Cream Bars
# Approach: Greedy counting sort|beats 100%
# Source: https://leetcode.com/problems/maximum-ice-cream-bars/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1833_MaximumIceCreamBars_Approach1:
    def maxIceCream(self, costs: List[int], coins: int) -> int:
        xMin = xMax = max(costs)
        freq = [0] * (xMax + 1)
        for x in costs:
            freq[x] += 1
            xMin = min(xMin, x)
        cnt = 0
        for x, f in enumerate(freq[xMin:], start=xMin):
            if f == 0:
                continue
            buy = min(coins // x, f)
            if buy == 0:
                break
            cnt += buy
            coins -= buy * x
        return cnt
