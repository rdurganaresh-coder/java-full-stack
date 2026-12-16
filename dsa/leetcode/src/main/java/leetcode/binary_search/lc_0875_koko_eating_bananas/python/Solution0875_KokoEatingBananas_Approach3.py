# Problem: Koko Eating Bananas
# Approach: Best Solution for Binary Search 🚀 in C++, Python and Java || 100% working
# Source: https://leetcode.com/problems/koko-eating-bananas/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0875_KokoEatingBananas_Approach3:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        l, r = 1, max(piles)

        while l <= r:
            mid = (l + r) // 2
            total_hours = sum((pile + mid - 1) // mid for pile in piles)

            if total_hours > h:
                l = mid + 1
            else:
                r = mid - 1

        return l
