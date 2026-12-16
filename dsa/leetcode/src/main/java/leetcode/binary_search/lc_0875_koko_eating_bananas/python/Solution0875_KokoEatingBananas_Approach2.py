# Problem: Koko Eating Bananas
# Approach: [Binary Search🔥] | Easiest Explanation and Code🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/koko-eating-bananas/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0875_KokoEatingBananas_Approach2:
    def minEatingSpeed(self, piles: List[int], h: int) -> int:
        l, r = 1, max(piles)
        ans = r

        while l <= r:
            mid = (l + r) // 2
            hours = sum((p + mid - 1) // mid for p in piles)

            if hours <= h:
                ans = mid
                r = mid - 1
            else:
                l = mid + 1

        return ans
