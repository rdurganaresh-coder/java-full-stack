# Problem: Longer Contiguous Segments of Ones than Zeros
# Approach: Very simple solution.
# Source: https://leetcode.com/problems/longer-contiguous-segments-of-ones-than-zeros/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1869_LongerContiguousSegmentsOfOnesThanZeros_Approach2:
    def checkZeroOnes(self, s: str) -> bool:
        max_ones = 0
        max_zeros = 0

        current_ones = 0
        current_zeros = 0

        for char in s:
            if char == '1':
                current_ones += 1
                max_zeros = max(max_zeros, current_zeros)
                current_zeros = 0
            else:
                current_zeros += 1
                max_ones = max(max_ones, current_ones)
                current_ones = 0

        max_ones = max(max_ones, current_ones)
        max_zeros = max(max_zeros, current_zeros)

        return max_ones > max_zeros
