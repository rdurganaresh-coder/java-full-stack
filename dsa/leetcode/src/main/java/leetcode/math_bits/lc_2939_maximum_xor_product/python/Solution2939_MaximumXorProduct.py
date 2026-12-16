# Problem: Maximum Xor Product
# Approach: Greedy + Bit Manipulation 🚀
# Source: https://leetcode.com/problems/maximum-xor-product/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2939_MaximumXorProduct:
    def maximumXorProduct(self, a: int, b: int, n: int) -> int:

        MOD = 10**9 + 7

        temp1 = a >> n
        temp2 = b >> n

        for i in range(n - 1, -1, -1):

            abit = (a >> i) & 1
            bbit = (b >> i) & 1

            if abit == bbit:
                # 00 -> choose x = 1
                # 11 -> choose x = 0
                # In both cases, final bits become 1.
                temp1 = (temp1 << 1) | 1
                temp2 = (temp2 << 1) | 1

            else:
                # Only one number can receive a 1.
                # Give it to the currently smaller number.
                if temp1 > temp2:
                    temp2 = (temp2 << 1) | 1
                    temp1 <<= 1
                else:
                    temp1 = (temp1 << 1) | 1
                    temp2 <<= 1

        return (temp1 * temp2) % MOD
