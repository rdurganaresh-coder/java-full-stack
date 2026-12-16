# Problem: Minimum Non-Zero Product of the Array Elements
# Approach: Recursion
# Source: https://leetcode.com/problems/minimum-non-zero-product-of-the-array-elements/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1969_MinimumNonZeroProductOfTheArrayElements_Approach2:
    def minNonZeroProduct(self, p: int) -> int:
        MOD = 10**9 + 7
        max_val = 2**p - 1

        def rec(x, y):
            if y == 0:
                return 1
            half = rec(x, y//2)
            if y % 2 == 0:
                return (half * half) % MOD
            else:
                return (half * half * x) % MOD

        mid = max_val // 2
        return (rec(max_val - 1, mid) * max_val) % MOD
