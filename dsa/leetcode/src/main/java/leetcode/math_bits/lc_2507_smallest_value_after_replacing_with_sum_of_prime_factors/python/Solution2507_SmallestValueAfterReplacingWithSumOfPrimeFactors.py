# Problem: Smallest Value After Replacing With Sum of Prime Factors
# Approach: Smallest Value After Prime Factor Sum (2507Q)
# Source: https://leetcode.com/problems/smallest-value-after-replacing-with-sum-of-prime-factors/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2507_SmallestValueAfterReplacingWithSumOfPrimeFactors:
    def smallestValue(self, n: int) -> int:
        def prime_factor_sum(x: int) -> int:
            total, num = 0, x
            factor = 2
            while factor * factor <= num:
                while num % factor == 0:
                    total += factor
                    num //= factor
                factor += 1
            if num > 1:
                total += num
            return total

        while True:
            s = prime_factor_sum(n)
            if s == n:  # stable (prime case)
                return n
            n = s
