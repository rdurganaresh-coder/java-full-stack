# Problem: Smallest Divisible Digit Product I
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/smallest-divisible-digit-product-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3345_SmallestDivisibleDigitProductI_Approach1:
    def smallestNumber(self, n: int, t: int) -> int:
        def check(num: int) -> bool:
            product = 1
            while num > 0:
                product *= num % 10
                num //= 10
                if product == 0:
                    break
            return product % t == 0

        while not check(n):
            n += 1
        return n
