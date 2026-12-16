# Problem: Find the Maximum Number of Elements in Subset
# Approach: Find Subsets using Frequency count | Memory Optimization | Simple Explanation
# Source: https://leetcode.com/problems/find-the-maximum-number-of-elements-in-subset/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2:
    def maximumLength(self, nums: list[int]) -> int:
        freq = Counter(nums)
        res = (freq.pop(1, 0) - 1) | 1

        for f in freq:
            x = f
            sq = isqrt(x)
            if sq * sq == x and freq.get(sq, 0) > 1:
                continue

            n = 0
            while x < 31623 and freq.get(x, 0) > 1:
                n += 2
                x *= x

            res = max(res, n + ((x in freq) << 1) - 1)

        return res
