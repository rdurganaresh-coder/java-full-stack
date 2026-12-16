# Problem: Special Array With X Elements Greater Than or Equal X
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/special-array-with-x-elements-greater-than-or-equal-x/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1608_SpecialArrayWithXElementsGreaterThanOrEqualX_Approach2:
    def specialArray(self, nums: List[int]) -> int:
        N = len(nums)

        freq = [0] * (N + 1)
        for num in nums:
            freq[min(N, num)] += 1

        num_greater_than_or_equal = 0
        for i in range(N, 0, -1):
            num_greater_than_or_equal += freq[i]
            if i == num_greater_than_or_equal:
                return i

        return -1
