# Problem: Maximum Product After K Increments
# Approach: Linear simple solution. No sorting. No heaps.
# Source: https://leetcode.com/problems/maximum-product-after-k-increments/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution2233_MaximumProductAfterKIncrements_Approach1:
    def maximumProduct(self, nums: List[int], k: int) -> int:

        c = Counter(nums)
        x = min(nums)    # First min

        for i in range(k):
            c[x] -= 1       # Remove min
            c[x + 1] += 1   # Insert min+1
            if c[x] == 0:   # Check if new min is x+1
                del c[x]
                x += 1

        MOD = int(1e9+7)    # Compute answer as a product
        ans = 1
        for x, cnt in c.items():
            for i in range(cnt):
                ans *= x
                ans %= MOD

        return ans
