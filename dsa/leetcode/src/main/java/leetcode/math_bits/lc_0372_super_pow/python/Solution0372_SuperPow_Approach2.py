# Problem: Super Pow
# Approach: A Beginner-Friendly Guide to Euler's Theorem & Binary Exponentiation
# Source: https://leetcode.com/problems/super-pow/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0372_SuperPow_Approach2:
    def pow(self, x, n, MOD):
        ans = 1
        x %= MOD

        while n > 0:
            if n & 1:
                ans = (ans * x) % MOD

            x = (x * x) % MOD
            n >>= 1

        return ans

    def superPow(self, a: int, b: List[int]) -> int:

        if a == 1:
            return 1

        num = 0

        for val in b:
            num = (num * 10 + val) % 1140

        # b is positive, so remainder 0 means
        # the exponent is a positive multiple of 1140.
        if num == 0:
            num = 1140

        return self.pow(a, num, 1337)
