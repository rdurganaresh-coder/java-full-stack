# Problem: Smallest Divisible Digit Product I
# Approach: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/smallest-divisible-digit-product-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3345_SmallestDivisibleDigitProductI_Approach3:
    def smallestNumber(self, n: int, t: int) -> int:
        while True:
            product = 1
            x = n

            while x > 0:
                product *= x % 10
                x //= 10

            if product % t == 0:
                return n

            n += 1
