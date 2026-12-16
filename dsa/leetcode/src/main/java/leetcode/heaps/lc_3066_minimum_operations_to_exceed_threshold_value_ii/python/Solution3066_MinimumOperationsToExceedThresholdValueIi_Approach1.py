# Problem: Minimum Operations to Exceed Threshold Value II
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/minimum-operations-to-exceed-threshold-value-ii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3066_MinimumOperationsToExceedThresholdValueIi_Approach1:
    def minOperations(self, nums: List[int], k: int) -> int:
        heapq.heapify(nums)

        num_operations = 0
        while nums[0] < k:
            x = heapq.heappop(nums)
            y = heapq.heappop(nums)
            heapq.heappush(nums, min(x, y) * 2 + max(x, y))

            num_operations += 1

        return num_operations
