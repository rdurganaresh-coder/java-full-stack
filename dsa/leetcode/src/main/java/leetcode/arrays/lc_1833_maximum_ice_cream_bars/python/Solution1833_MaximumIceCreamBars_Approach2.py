# Problem: Maximum Ice Cream Bars
# Approach: Counting Sort Greedy Approach | Explained
# Source: https://leetcode.com/problems/maximum-ice-cream-bars/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1833_MaximumIceCreamBars_Approach2:
    def maxIceCream(self, costs: List[int], coins: int) -> int:
        cnt = Counter(costs); ans = 0
        for c in range(1, max(cnt) + 1):
            buy = min(cnt[c], coins // c)
            ans += buy
            coins -= buy * c
        return ans
