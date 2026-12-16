# Problem: Minimum Penalty for a Shop
# Approach: Single Pass with Running Score Approach | Explained
# Source: https://leetcode.com/problems/minimum-penalty-for-a-shop/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2483_MinimumPenaltyForAShop_Approach3:
    def bestClosingTime(self, customers: str) -> int:

        x = y = z = 0

        for i, ch in enumerate(customers):
            z += 1 if ch == "Y" else -1
            if z > y:
                y, x = z, i + 1 

        return x
