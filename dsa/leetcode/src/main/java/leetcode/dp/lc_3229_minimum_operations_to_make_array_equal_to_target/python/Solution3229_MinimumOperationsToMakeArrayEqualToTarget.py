# Problem: Minimum Operations to Make Array Equal to Target
# Approach: O(n) - keep track of how many increments & decrements are done till now
# Source: https://leetcode.com/problems/minimum-operations-to-make-array-equal-to-target/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3229_MinimumOperationsToMakeArrayEqualToTarget:
    def minimumOperations(self, nums: List[int], target: List[int]) -> int:
        n = len(nums)
        incr = decr = ops = 0

        for i in range(n):
            diff = target[i] - nums[i]

            if diff > 0:
                if incr < diff:
                    ops += diff - incr
                incr = diff
                decr = 0
            elif diff < 0:
                if diff < decr:
                    ops += decr - diff
                decr = diff
                incr = 0
            else:
                incr = decr = 0

        return ops
