# Problem: Maximum Number of Pairs in Array
# Approach: Simple Python Solution - Beats 100%
# Source: https://leetcode.com/problems/maximum-number-of-pairs-in-array/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from collections import Counter

class Solution2341_MaximumNumberOfPairsInArray:
    def numberOfPairs(self, nums: list[int]) -> list[int]:
        counts = Counter(nums)
        pairs, left = 0, 0
        for v in counts.values():
            pairs += v >> 1
            left += v & 1
        return [pairs, left]
