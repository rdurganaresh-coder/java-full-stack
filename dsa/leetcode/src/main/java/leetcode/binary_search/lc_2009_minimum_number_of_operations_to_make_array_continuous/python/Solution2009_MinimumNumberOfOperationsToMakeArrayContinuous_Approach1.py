# Problem: Minimum Number of Operations to Make Array Continuous
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-array-continuous/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach1:
    def minOperations(self, nums: List[int]) -> int:
        n = len(nums)
        ans = n
        new_nums = sorted(set(nums))

        for i in range(len(new_nums)):
            left = new_nums[i]
            right = left + n - 1
            j = bisect_right(new_nums, right)
            count = j - i
            ans = min(ans, n - count)

        return ans
