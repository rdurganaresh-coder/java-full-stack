# Problem: Reverse Bits
# Approach: Reverse like a normal integer | Beats 100%
# Source: https://leetcode.com/problems/reverse-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0190_ReverseBits_Approach1:
    def reverseBits(self, n: int) -> int:
        res = 0
        for i in range(32):
            res = (res << 1) | (n & 1)
            n >>= 1
        return res
