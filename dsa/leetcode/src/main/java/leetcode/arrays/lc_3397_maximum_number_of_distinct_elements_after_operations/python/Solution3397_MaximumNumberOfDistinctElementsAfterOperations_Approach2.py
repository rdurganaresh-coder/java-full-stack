# Problem: Maximum Number of Distinct Elements After Operations
# Approach: Maximum Number of Distinct Elements After Operations | Most Efficient | Java | C++ | C | Python3
# Source: https://leetcode.com/problems/maximum-number-of-distinct-elements-after-operations/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution3397_MaximumNumberOfDistinctElementsAfterOperations_Approach2:
    def maxDistinctElements(self, nums: List[int], k: int) -> int:
        if not nums:
            return 0
        nums.sort()
        count = 0
        prev = -(1 << 30)
        for a in nums:
            low = a - k
            high = a + k
            x = prev + 1
            if x < low:
                x = low
            if x <= high:
                count += 1
                prev = x
        return count
