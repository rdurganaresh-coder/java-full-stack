# Problem: Reverse Bits
# Approach: ✅ 🔥 0 ms Runtime Beats 100% User🔥||  Code Idea ✅ ||  Algorithm & Solving Step  ✅ ||
# Source: https://leetcode.com/problems/reverse-bits/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0190_ReverseBits_Approach2:
    def reverseBits(self, n: int) -> int:
        result = 0
        for _ in range(32):
            bit = n & 1            # Extract the least significant bit
            result = (result << 1) | bit # Append the bit to the result
            n >>= 1                # Right-shift n to process the next bit
        return result
