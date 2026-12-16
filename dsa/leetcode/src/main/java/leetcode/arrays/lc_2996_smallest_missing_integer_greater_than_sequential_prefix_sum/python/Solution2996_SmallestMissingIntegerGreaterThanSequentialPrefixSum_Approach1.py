# Problem: Smallest Missing Integer Greater Than Sequential Prefix Sum
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach1:
    def missingInteger(self, nums: list[int]) -> int:
        total = nums[0]

        for a, b in pairwise(nums):
            if b == a + 1:
                total += b
            else:
                break

        num_set = set(nums)

        while total in num_set:
            total += 1

        return total
