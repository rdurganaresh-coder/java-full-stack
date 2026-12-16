# Problem: Largest Combination With Bitwise AND Greater Than Zero
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/largest-combination-with-bitwise-and-greater-than-zero/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2275_LargestCombinationWithBitwiseAndGreaterThanZero_Approach1:
    def largestCombination(self, candidates: List[int]) -> int:
        # Initialize a list to store the count of each bit position.
        bit_count = [0] * 24
        for i in range(24):
            for num in candidates:
                # Check if the i-th bit is set.
                if (num & (1 << i)) != 0:
                    bit_count[i] += 1

        return max(bit_count)
