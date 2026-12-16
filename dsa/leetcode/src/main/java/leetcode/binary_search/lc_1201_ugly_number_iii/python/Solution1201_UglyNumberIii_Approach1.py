# Problem: Ugly Number III
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/ugly-number-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1201_UglyNumberIii_Approach1:
    def nthUglyNumber(self, n: int, a: int, b: int, c: int) -> int:
        # Precompute four LCMs so each evaluation of f(x) takes O(1) time.
        lab = math.lcm(a, b)
        lac = math.lcm(a, c)
        lbc = math.lcm(b, c)
        labc = math.lcm(lab, c)

        # Inclusion-exclusion: count the ugly numbers in [1, x].
        def countUgly(x: int) -> int:
            return (
                x // a
                + x // b
                + x // c
                - x // lab
                - x // lac
                - x // lbc
                + x // labc
            )

        # Binary search for the smallest x with f(x) >= n, the n-th ugly number.
        lo, hi = 1, 2 * 10**9
        while lo < hi:
            mid = (lo + hi) // 2
            if countUgly(mid) >= n:
                hi = mid
            else:
                lo = mid + 1
        return lo
