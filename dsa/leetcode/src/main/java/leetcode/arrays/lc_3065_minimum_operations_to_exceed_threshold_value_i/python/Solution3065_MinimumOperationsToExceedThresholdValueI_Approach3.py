# Problem: Minimum Operations to Exceed Threshold Value I
# Approach: Easy to understand || Python || 0 ms
# Source: https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-i/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3065_MinimumOperationsToExceedThresholdValueI_Approach3:
    def minOperations(self, nums: List[int], k: int) -> int:
        nums.sort()
        for i in range(len(nums)):
            if nums[i]>=k:
                return i
        return 0
