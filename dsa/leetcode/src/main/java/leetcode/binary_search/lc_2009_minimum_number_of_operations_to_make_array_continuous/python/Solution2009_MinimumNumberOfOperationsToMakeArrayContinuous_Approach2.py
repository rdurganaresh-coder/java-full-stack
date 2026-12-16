# Problem: Minimum Number of Operations to Make Array Continuous
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/minimum-number-of-operations-to-make-array-continuous/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2:
    def minOperations(self, nums: List[int]) -> int:
        n = len(nums)
        ans = n
        new_nums = sorted(set(nums))
        j = 0

        for i in range(len(new_nums)):
            while j < len(new_nums) and new_nums[j] < new_nums[i] + n:
                j += 1

            count = j - i
            ans = min(ans, n - count)

        return ans
