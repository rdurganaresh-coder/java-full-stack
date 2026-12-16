# Problem: Maximum Absolute Sum of Any Subarray
# Approach: Official Editorial #2
# Source: https://leetcode.com/problems/maximum-absolute-sum-of-any-subarray/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1749_MaximumAbsoluteSumOfAnySubarray_Approach2:
    def maxAbsoluteSum(self, nums):
        min_prefix_sum = 0
        max_prefix_sum = 0
        prefix_sum = 0

        for num in nums:
            prefix_sum += num

            min_prefix_sum = min(min_prefix_sum, prefix_sum)
            max_prefix_sum = max(max_prefix_sum, prefix_sum)

        return max_prefix_sum - min_prefix_sum
