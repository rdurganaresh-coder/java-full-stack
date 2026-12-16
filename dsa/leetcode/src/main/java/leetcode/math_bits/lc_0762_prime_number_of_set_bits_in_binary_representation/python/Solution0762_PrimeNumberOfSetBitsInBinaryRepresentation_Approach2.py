# Problem: Prime Number of Set Bits in Binary Representation
# Approach: 🌟 3ms | Beats 72.17% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
# Source: https://leetcode.com/problems/prime-number-of-set-bits-in-binary-representation/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0762_PrimeNumberOfSetBitsInBinaryRepresentation_Approach2:
    def countPrimeSetBits(self, left: int, right: int) -> int:
        primes = {2,3,5,7,11,13,17,19}

        ans = 0

        for num in range(left, right + 1):
            set_bits = bin(num).count('1')

            if set_bits in primes:
                ans += 1

        return ans
