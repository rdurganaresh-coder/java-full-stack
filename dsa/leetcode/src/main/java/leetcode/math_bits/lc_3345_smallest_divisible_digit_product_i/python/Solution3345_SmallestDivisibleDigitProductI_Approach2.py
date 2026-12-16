# Problem: Smallest Divisible Digit Product I
# Approach: Closed-Form Solution | No Brute Force || O(1) TC SC | Beats 100%
# Source: https://leetcode.com/problems/smallest-divisible-digit-product-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3345_SmallestDivisibleDigitProductI_Approach2:
    def smallestNumber(self, n: int, t: int) -> int:
        q, r = divmod(n, 10)

        req = t // gcd(max(q, 1), t)
        nxt = ((r + req - 1) // req) * req
        x = nxt - (nxt - 10) * (nxt // 10)

        return q * 10 + x
