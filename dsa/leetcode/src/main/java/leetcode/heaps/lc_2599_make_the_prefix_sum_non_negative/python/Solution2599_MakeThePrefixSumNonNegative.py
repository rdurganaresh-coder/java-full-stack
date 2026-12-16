# Problem: Make the Prefix Sum Non-negative
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/make-the-prefix-sum-non-negative/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution2599_MakeThePrefixSumNonNegative:
    def makePrefSumNonNegative(self, nums):
        operations = 0
        prefix_sum = 0
        pq = []

        for num in nums:
            # Push negative elements to the min heap.
            if num < 0:
                heapq.heappush(pq, num)

            prefix_sum += num
            # Pop the minimum element from the heap and subtract from the sum.
            if prefix_sum < 0:
                prefix_sum -= heapq.heappop(pq)
                # Increment the operations required.
                operations += 1

        return operations
