# Problem: Minimum Bit Flips to Convert Number
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-bit-flips-to-convert-number/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2220_MinimumBitFlipsToConvertNumber_Approach1:
    def minBitFlips(self, start: int, goal: int) -> int:
        count = 0
        while start > 0 or goal > 0:
            # Increment count if the current bits differ
            if (start & 1) != (goal & 1):
                count += 1
            # Shift both numbers to the right to check the next bits
            start >>= 1
            goal >>= 1
        return count
