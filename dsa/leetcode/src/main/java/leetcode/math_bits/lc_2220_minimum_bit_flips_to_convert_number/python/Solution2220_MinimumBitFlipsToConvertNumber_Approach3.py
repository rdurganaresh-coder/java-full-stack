# Problem: Minimum Bit Flips to Convert Number
# Approach: Official Editorial #3
# Source: https://leetcode.com/problems/minimum-bit-flips-to-convert-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2220_MinimumBitFlipsToConvertNumber_Approach3:
    def minBitFlips(self, start: int, goal: int) -> int:
        # XOR to find differing bits
        xor_result = start ^ goal
        count = 0
        # Count the number of 1s in xor_result (differing bits)
        while xor_result:
            count += xor_result & 1  # Increment if the last bit is 1
            xor_result >>= 1  # Shift right to process the next bit
        return count
