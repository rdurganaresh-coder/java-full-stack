# Problem: Preimage Size of Factorial Zeroes Function
# Approach: Preimage Size of Factorial Zeroes Function | Numerical Methods
# Source: https://leetcode.com/problems/preimage-size-of-factorial-zeroes-function/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0793_PreimageSizeOfFactorialZeroesFunction:
    def preimageSizeFZF(self, k: int) -> int:
        def trailingZeroes(n: int) -> int:
            return sum(n // (5 ** i) for i in range(1, 14))

        start = k * 4
        while True:
            H = trailingZeroes(start)
            if H == k:
                return 5
            if H > k:
                break
            start += 1
        return 0
