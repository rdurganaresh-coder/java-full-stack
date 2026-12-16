# Problem: Number of Ways to Rearrange Sticks With K Sticks Visible
# Approach: Python Hard
# Source: https://leetcode.com/problems/number-of-ways-to-rearrange-sticks-with-k-sticks-visible/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1866_NumberOfWaysToRearrangeSticksWithKSticksVisible_Approach3:
    def rearrangeSticks(self, n: int, k: int) -> int:
        MOD = 10 ** 9 + 7


        @cache
        def calc(n, k):
            if k < 0:
                return 0

            if n == 0:
                if k == 0:
                    return 1
                return 0

            total = calc(n-1, k-1) % MOD
            total += calc(n-1, k) * (n - 1) % MOD
            return total % MOD





        t = calc(n, k)
        calc.cache_clear()
        return t % MOD
