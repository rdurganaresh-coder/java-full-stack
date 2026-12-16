# Problem: Number of 1 Bits
# Approach: 【Video】Use bitwise AND 1(= & 1)
# Source: https://leetcode.com/problems/number-of-1-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0191_NumberOf1Bits_Approach1:
    def hammingWeight(self, n: int) -> int:
        res = 0

        for i in range(32):
            if (n >> i) & 1:
                res += 1

        return res
