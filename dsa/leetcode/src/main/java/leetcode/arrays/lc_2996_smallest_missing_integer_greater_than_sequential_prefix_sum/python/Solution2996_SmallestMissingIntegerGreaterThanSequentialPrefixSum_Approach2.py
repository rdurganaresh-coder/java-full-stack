# Problem: Smallest Missing Integer Greater Than Sequential Prefix Sum
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/smallest-missing-integer-greater-than-sequential-prefix-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2996_SmallestMissingIntegerGreaterThanSequentialPrefixSum_Approach2:
    def missingInteger(self, nums: list[int]) -> int:
        prefix_len = 1
        num_set = set(nums)

        for prev, curr in zip(nums, nums[1:]):
            if curr == prev + 1:
                prefix_len += 1
            else:
                break

        total = (nums[prefix_len - 1] + nums[0]) * prefix_len // 2
        while total in num_set:
            total += 1

        return total
