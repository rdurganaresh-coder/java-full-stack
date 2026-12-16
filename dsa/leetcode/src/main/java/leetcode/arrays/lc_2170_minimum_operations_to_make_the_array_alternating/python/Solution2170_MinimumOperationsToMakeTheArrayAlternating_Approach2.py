# Problem: Minimum Operations to Make the Array Alternating
# Approach: Python
# Source: https://leetcode.com/problems/minimum-operations-to-make-the-array-alternating/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2170_MinimumOperationsToMakeTheArrayAlternating_Approach2:
    def minimumOperations(self, nums: list[int]) -> int:
        # count the even- and odd-indexed nums
        evens = Counter(islice(nums, 0, None, 2))
        odds = Counter(islice(nums, 1, None, 2))

        # dummy values so most_common(2) pads with zero counts
        evens[-1] = evens[-2] = odds[-1] = odds[-2] = 0

        # track the num and count of first and second most common evens and odds
        (e1_n, e1_c), (_, e2_c) = evens.most_common(2)
        (o1_n, o1_c), (_, o2_c) = odds.most_common(2)

        if e1_n != o1_n:
            return len(nums) - (e1_c + o1_c)

        return len(nums) - max(e2_c + o1_c, e1_c + o2_c)
