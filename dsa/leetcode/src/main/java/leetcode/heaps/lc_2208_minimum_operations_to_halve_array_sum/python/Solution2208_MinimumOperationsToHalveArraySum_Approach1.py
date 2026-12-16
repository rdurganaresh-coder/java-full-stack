# Problem: Minimum Operations to Halve Array Sum
# Approach: Minimum Operations to Halve Array Sum
# Source: https://leetcode.com/problems/minimum-operations-to-halve-array-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


import heapq

class Solution2208_MinimumOperationsToHalveArraySum_Approach1:
    def halveArray(self, nums: list[int]) -> int:
        total = sum(nums)
        target = total / 2

        heap = [-x for x in nums]
        heapq.heapify(heap)

        curr_sum = total
        operations = 0

        while curr_sum > target:
            largest = -heapq.heappop(heap)
            reduced = largest / 2
            curr_sum -= reduced
            heapq.heappush(heap, -reduced)
            operations += 1

        return operations
