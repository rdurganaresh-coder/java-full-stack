# Problem: Concatenation of Consecutive Binary Numbers
# Approach: Concatenation of Consecutive Binary Numbers | 🚀🚀Beats 100% 🚀🚀
# Source: https://leetcode.com/problems/concatenation-of-consecutive-binary-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1680_ConcatenationOfConsecutiveBinaryNumbers_Approach1:
    def concatenatedBinary(self, n: int) -> int:
        MOD = 10**9 + 7

        result = 0
        bit_length = 0

        for i in range(1, n + 1):

            # If i is a power of 2, increase bit length
            if (i & (i - 1)) == 0:
                bit_length += 1

            # Shift result and append i
            result = ((result << bit_length) | i) % MOD

        return result
