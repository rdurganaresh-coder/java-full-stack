# Problem: Minimum Size Subarray Sum
# Approach: Easy Approach || Beats 100 % || Sliding Window
# Source: https://leetcode.com/problems/minimum-size-subarray-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0209_MinimumSizeSubarraySum_Approach3:
    def minSubArrayLen(self, target: int, nums: List[int]) -> int:
        l, s, m = 0, 0, float('inf')
        for r in range(len(nums)):
            s += nums[r]
            while s >= target:
                m = min(m, r - l + 1)
                s -= nums[l]
                l += 1
        return 0 if m == float('inf') else m
