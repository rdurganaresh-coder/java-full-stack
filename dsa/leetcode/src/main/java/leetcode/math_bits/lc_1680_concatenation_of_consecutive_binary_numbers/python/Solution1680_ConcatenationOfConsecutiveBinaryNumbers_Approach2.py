# Problem: Concatenation of Consecutive Binary Numbers
# Approach: Efficient Binary Concatenation Using Bit Manipulation and Power-of-Two Bit Tracking
# Source: https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach2:
    def concatenatedBinary(self, n: int) -> int:
        MOD = 10**9 + 7
        res = 0
        bits = 0

        for i in range(1, n+1):
            if (i & (i-1)) == 0:
                bits += 1
            res = ((res << bits) | i) % MOD

        return res
